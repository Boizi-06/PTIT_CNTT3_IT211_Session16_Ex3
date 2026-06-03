package com.example.ex3;

import com.example.ex3.entity.User;
import com.example.ex3.security.UserPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public class TestPrincipal {

    public static void main(String[] args) {

        User user = new User(
                1L,
                "alice",
                "123456",
                "USER",
                true
        );

        UserPrincipal principal = new UserPrincipal(
                user,
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );

        System.out.println(principal.getUsername());
        System.out.println(principal.getPassword());
        System.out.println(principal.isEnabled());
    }
}