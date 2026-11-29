package com.campus.trade.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  //后面补的 随便写一个密文的例子  $2a $10 $N9qo8uLOickgx2ZMRZo MyeIjZAgcfl7p92ldGxad68LJZdL17lhWy 22 31
    }

}
