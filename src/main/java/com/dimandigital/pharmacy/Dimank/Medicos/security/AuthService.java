package com.dimandigital.pharmacy.Dimank.Medicos.security;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.LoginRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.RegisterRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.*;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Role;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.dimandigital.pharmacy.Dimank.Medicos.util.Messages;

import java.awt.print.Pageable;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // login --user
    public LoginResponseDto login(LoginRequestDto loginRequestDto, HttpServletResponse response) {
        log.info("Login attempt for email: {}", loginRequestDto.getEmail());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getEmail(),
                        loginRequestDto.getPassword()));

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(Messages.ERR_AUTH_USER_NOT_FOUND));

        if (!user.getActive()) {
            throw new RuntimeException("Your account is blocked. Please contact support");
        }

        String accessToken = authUtil.generateAccessToken(user);
        String refreshToken = authUtil.generateRefreshToken(user);

        CookieUtil.addCookie(response, "access_token", accessToken, 60 * 60 * 1000);
        CookieUtil.addCookie(response, "refresh_token", refreshToken, 7 * 24 * 60 * 60);

        return new LoginResponseDto(
                user.getUserId(),
                accessToken,
                refreshToken,
                Messages.OK);
    }

    // register --user
    public RegisterResponseDto register(RegisterRequestDto registerRequestDto, HttpServletResponse response) {
        User user = userRepository.findByEmail(registerRequestDto.getEmail()).orElse(null);
        if (user != null) {
            throw new IllegalArgumentException("User already Exist");
        }
        user = userRepository.save(User.builder()
                .email(registerRequestDto.getEmail())
                .name(registerRequestDto.getName())
                .mobileNumber(registerRequestDto.getMobileNumber())
                .alterNateMobileNumber(registerRequestDto.getAlternateNumber())
                .password(passwordEncoder.encode(registerRequestDto.getPassword()))
                .build());

        String accessToken = authUtil.generateAccessToken(user);
        String refreshToken = authUtil.generateRefreshToken(user);

        CookieUtil.addCookie(response, "access_token", accessToken, 60 * 60 * 1000);
        CookieUtil.addCookie(response, "refresh_token", refreshToken, 7 * 24 * 60 * 60);

        return new RegisterResponseDto(user.getUserId(), accessToken, refreshToken, Messages.CREATED);

    }

    // logout --user
    public LogoutResponseDto logout(HttpServletResponse response) {
        CookieUtil.deleteCookie(response, "access_token");
        CookieUtil.deleteCookie(response, "refresh_token");
        return new LogoutResponseDto(Messages.OK, 200);
    }

    // delete --account
    public void deleteMyAccount(HttpServletResponse response) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(Messages.ERR_AUTH_USER_NOT_FOUND));
        userRepository.delete(user);
        CookieUtil.deleteCookie(response, "access_token");
        CookieUtil.deleteCookie(response, "refresh_token");

    }

    // get all Users --only for admin
    public Page<UsersResponseDto> getAllUser(Integer page, Integer size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return userRepository.findAll(pageable)
                .map(user -> new UsersResponseDto(
                        user.getUserId().toString(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole().name(),
                        user.getCreatedAt().toString()));
    }

    // update user Role --only for admin
    public GlobalResponseDto updateUserRole(UUID userId, Role role) {
        User user = userRepository.findByUserId(userId).orElse(null);
        if (user == null) {
            return new GlobalResponseDto(Messages.ERR_AUTH_USER_NOT_FOUND, 404);
        }
        user.setRole(role);
        userRepository.save(user);
        return new GlobalResponseDto(Messages.UPDATED, 200);

    }

    // block user --only for admin
    public GlobalResponseDto blockUser(UUID userId) {
        User user = userRepository.findByUserId(userId).orElse(null);
        if (user == null) {
            return new GlobalResponseDto(Messages.ERR_AUTH_USER_NOT_FOUND, 404);
        }
        user.setActive(false);
        userRepository.save(user);
        return new GlobalResponseDto(Messages.UPDATED, 200);
    }

    // unblock user --only for admin
    public GlobalResponseDto unblockUser(UUID userId) {
        User user = userRepository.findByUserId(userId).orElse(null);
        if (user == null) {
            return new GlobalResponseDto(Messages.ERR_AUTH_USER_NOT_FOUND, 404);
        }
        user.setActive(true);
        userRepository.save(user);
        return new GlobalResponseDto(Messages.UPDATED, 200);
    }

}
