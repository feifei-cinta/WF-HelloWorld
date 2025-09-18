package com.xueshu.helloworldtest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/hello").authenticated()  // /api/hello需要认证
                        .anyRequest().permitAll()                      // 其他请求允许所有访问
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/api/hello", true)         // 登录成功后跳转到/api/hello
                        .permitAll()                                   // 允许所有人访问登录页面
                )
                .httpBasic(withDefaults());                        // 启用HTTP基本认证

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("test")      // 用户名
                .password("123456")    // 密码
                .roles("USER")         // 角色
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}