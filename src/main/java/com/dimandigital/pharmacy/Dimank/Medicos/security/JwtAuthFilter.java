package com.dimandigital.pharmacy.Dimank.Medicos.security;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@Slf4j
@AllArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;
    private final AuthUtil authUtil;
    private final HandlerExceptionResolver handlerExceptionResolver;
    private final CookieUtil cookieUtil;

    private static final String ACCESS_TOKEN_COOKIE = "access_token";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        try {
            log.info("Incoming request: {}", request.getRequestURI());

            cookieUtil.getTokenFromCookie(request, ACCESS_TOKEN_COOKIE)
                    .ifPresent(accessTokenCookie -> {
                        String token = accessTokenCookie.getValue();
                        if (authUtil.isTokenValid(token)) {
                            String userId = authUtil.getUserIdFromToken(token);
                            User user = userRepository.findByUserId(UUID.fromString(userId))
                                    .orElseThrow(() -> new RuntimeException("User not found"));

                            UsernamePasswordAuthenticationToken authenticationToken =
                                    new UsernamePasswordAuthenticationToken(
                                            user,
                                            null,
                                            List.of(new SimpleGrantedAuthority(user.getRole().name()))
                                    );

                            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                        }
                    });

            filterChain.doFilter(request, response);

        } catch (Exception e) {
            log.error("Error in JwtAuthFilter:", e);
            handlerExceptionResolver.resolveException(request, response, null, e);
        }
    }
}
