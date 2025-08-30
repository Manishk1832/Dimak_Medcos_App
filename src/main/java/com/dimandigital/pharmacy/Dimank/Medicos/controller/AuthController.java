package com.dimandigital.pharmacy.Dimank.Medicos.controller;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.LoginRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.RegisterRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.LoginResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.RegisterResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.security.AuthService;
import com.dimandigital.pharmacy.Dimank.Medicos.security.CookieUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

   @PostMapping("/login")
  public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginResponseDto,HttpServletResponse response){
     return ResponseEntity.ok(authService.login(loginResponseDto,response));
   }

   @PostMapping("/signup")
    public ResponseEntity<RegisterResponseDto> singup(@RequestBody RegisterRequestDto registerRequestDto,HttpServletResponse response){
       return ResponseEntity.ok(authService.register(registerRequestDto,response));
   }

   @DeleteMapping("/delete/me")
   public ResponseEntity<String> deleteMyAccount(HttpServletResponse response){
       authService.deleteMyAccount(response);
       return ResponseEntity.ok("Your account has been deleted successfully");
   }

   @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response){
       return ResponseEntity.ok(authService.logout(response));
   }


}
