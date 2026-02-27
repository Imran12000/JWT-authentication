package com.jwt.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class Myconfig {

    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails userDetails= User.builder().username("Imran").password(passwordEncoder().encode("abc")).roles("ADMIN").build();
       UserDetails user= User.builder().username("sonu").password(passwordEncoder().encode("abcd")).roles("ADMIN").build();

        return new InMemoryUserDetailsManager(userDetails,user);

    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
