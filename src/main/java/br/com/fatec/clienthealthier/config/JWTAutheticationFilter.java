package br.com.fatec.clienthealthier.config;

import br.com.fatec.clienthealthier.model.CustomUserDetails;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.vo.UserJWTVO;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import static br.com.fatec.clienthealthier.config.SecurityConstants.SECRET;

public class JWTAutheticationFilter extends UsernamePasswordAuthenticationFilter {

    private final AuthenticationManager authenticationManager;

    public JWTAutheticationFilter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {

        try {
            HashMap creds = new ObjectMapper().readValue(request.getInputStream(), HashMap.class);

            return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    creds.get("email"),
                    creds.get("password"),
                    new ArrayList<>()
            ));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authResult) throws IOException, ServletException {
        String token = JWT.create()
                .withSubject(((CustomUserDetails) authResult.getPrincipal()).getUsername())
                .sign(Algorithm.HMAC512(SECRET.getBytes()));

        CustomUserDetails userDetails = (CustomUserDetails) authResult.getPrincipal();

        UserJWTVO userJWTVO = new UserJWTVO(
                userDetails.user().getId(),
                userDetails.user().getName(),
                userDetails.user().getSurname(),
                userDetails.getUsername(),
                token
        );

        String body = new Gson().toJson(userJWTVO);

        response.addHeader("Content-Type", "application/json;charset=UTF-8");
        response.getWriter().write(body);
        response.getWriter().flush();
    }
}
