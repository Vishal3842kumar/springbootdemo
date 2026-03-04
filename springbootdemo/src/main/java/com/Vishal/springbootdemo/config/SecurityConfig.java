package com.Vishal.springbootdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
        UserDetails userDetailsOne = User.withUsername("user1")
                .password(passwordEncoder().encode("pass")).build();

        UserDetails userDetailsTwo = User.withUsername("user2")
                .password(passwordEncoder().encode("pass2")).build();

        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder().encode("admin")).build();

        return new InMemoryUserDetailsManager(userDetailsOne,userDetailsTwo,admin);


    }
    @Bean
    PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
