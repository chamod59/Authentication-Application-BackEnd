package com.chamod.authify.filter;

import com.chamod.authify.service.AppUserDetailsService;
import com.chamod.authify.utill.JwtUtill;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtCustomFilter extends OncePerRequestFilter {

    private final AppUserDetailsService appUserDetailsService;
    private final JwtUtill jwtUtill;

    private static final List<String> PUBLIC_URLS = List.of("/login","/register","/send-reset-opt","/reset-password","/logout");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getServletPath();

        if(PUBLIC_URLS.contains(path)){
            filterChain.doFilter(request, response);
            return;
        }
        String jwt = null;
        String email = null;

        ///   /////////////////////

        filterChain.doFilter(request, response);
    }
}
