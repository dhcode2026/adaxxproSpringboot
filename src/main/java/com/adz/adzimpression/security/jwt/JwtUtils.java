package com.adz.adzimpression.security.jwt;

import com.adz.adzimpression.security.service.CustomUserDetails;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {


    @Value("${jwt.expiration}")
    private Long jwtExpiration;
    @Value("${jwt.secret}")
    private String secret;

    public String getJwtFromHeader(HttpServletRequest request)
    {
        String jwtBearer = request.getHeader("Authorization");

        if (jwtBearer!= null && jwtBearer.startsWith("Bearer "))
        {
             return jwtBearer.substring(7);
        }
        return null;
    }

    public String generateTokenFromUserName(CustomUserDetails customUserDetails)
    {
        String email = customUserDetails.getEmail();

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date().getTime()+jwtExpiration)))
                .signWith(key())
                .compact();

    }

    public String getEmailFromJwt(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public Key key() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public boolean validateJwt(String authToken) {

        try {
            Jwts.parserBuilder()
                    .setSigningKey(key())
                    .build()
                    .parseClaimsJws(authToken);

            return true;

        } catch (ExpiredJwtException e) {
            System.out.println("JWT expired");
        } catch (MalformedJwtException e) {
            System.out.println("Invalid JWT format");
        } catch (SignatureException e) {
            System.out.println("Invalid JWT signature");
        } catch (JwtException e) {
            System.out.println("JWT error");
        }

        return false;
    }


}
