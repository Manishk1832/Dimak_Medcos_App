package com.dimandigital.pharmacy.Dimank.Medicos.security;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.LoginRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.RegisterRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.LoginResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.LogoutResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.RegisterResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.sql.Delete;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class AuthService {
   private final AuthenticationManager authenticationManager;
   private final AuthUtil authUtil;
   private final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto,HttpServletResponse response){
        log.info("Login attempt for email: {}", loginRequestDto.getEmail());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getEmail(),
                        loginRequestDto.getPassword()
                )
        );

        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found after authentication"));

        String accessToken = authUtil.generateAccessToken(user);
        String refreshToken = authUtil.generateRefreshToken(user);

        CookieUtil.addCookie(response,"access_token",accessToken,60);
        CookieUtil.addCookie(response,"refresh_token",refreshToken,7 * 24 * 60 * 60);

        return new LoginResponseDto(
                user.getUserId(),
                accessToken,
                refreshToken,
                "Login Successfully"
        );
    }

   public RegisterResponseDto register(RegisterRequestDto registerRequestDto,HttpServletResponse response){
     User user = userRepository.findByEmail(registerRequestDto.getEmail()).orElse(null);
        if (user!=null){
         throw  new IllegalArgumentException("User already Exist");
        }
      user = userRepository.save(User.builder()
              .email(registerRequestDto.getEmail())
              .name(registerRequestDto.getName())
              .mobileNumber(registerRequestDto.getMobileNumber())
              .alterNateMobileNumber(registerRequestDto.getAlternateNumber())
                      .password(passwordEncoder.encode(registerRequestDto.getPassword()))
              .build()
      );

     String accessToken = authUtil.generateAccessToken(user);
     String refreshToken = authUtil.generateRefreshToken(user);

       CookieUtil.addCookie(response,"access_token",accessToken,60);
       CookieUtil.addCookie(response,"refresh_token",refreshToken,7 * 24 * 60 * 60);


       return  new RegisterResponseDto(user.getUserId(),accessToken,refreshToken,"Signup Successfully");

   }

   public LogoutResponseDto  logout(HttpServletResponse response){
       CookieUtil.deleteCookie(response, "access_token");
       CookieUtil.deleteCookie(response, "refresh_token");
       return new LogoutResponseDto("Logged out successfully","200");
   }

   public void deleteMyAccount (HttpServletResponse response){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not Found"));

        userRepository.delete(user);
       CookieUtil.deleteCookie(response, "access_token");
       CookieUtil.deleteCookie(response, "refresh_token");





   }






}
