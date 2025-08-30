package com.dimandigital.pharmacy.Dimank.Medicos.security;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;

@Component
public class CookieUtil {

    public static void addCookie(HttpServletResponse response,String name, String value, int maxAge){
        Cookie cookie = new Cookie(name,value);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(maxAge);
        response.addCookie(cookie);
    }

    public static void deleteCookie(HttpServletResponse response,String name){
        Cookie cookie = new Cookie(name,null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }

    public Optional<Cookie> getTokenFromCookie(HttpServletRequest request, String name){
        if(request.getCookies()==null){
            return Optional.empty();
        }
        return Arrays.stream(request.getCookies())
                .filter(cookie->cookie.getName().equals(name))
                .findFirst();
    }
}
