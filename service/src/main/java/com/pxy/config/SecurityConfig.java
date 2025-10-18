//package com.pxy.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.web.SecurityFilterChain;
//
//import static org.springframework.security.config.Customizer.withDefaults;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                // 授权配置：配置URL的访问权限
//                .authorizeHttpRequests(authz -> authz
//                        .requestMatchers("/user/hello","/user/login").permitAll() // 允许所有人访问
//                        .requestMatchers("/user/list").hasRole("USER")    // 需要 USER 角色
//                        //.requestMatchers("/admin/**").hasRole("ADMIN")  // 需要 ADMIN 角色
//                        //.anyRequest().authenticated()                   // 任何其他请求都需要认证
//                        .anyRequest().permitAll()                   // 任何其他请求都需要认证
//                )
////                // 表单登录配置
////                .formLogin(form -> form
////                        .loginPage("/login")          // 自定义登录页路径
////                        .defaultSuccessUrl("/dashboard") // 登录成功后的默认跳转页
////                        .permitAll()
////                )
////                // 退出登录配置
////                .logout(logout -> logout
////                        .logoutSuccessUrl("/login?logout")
////                        .permitAll()
////                )
//                // 记住我功能
//                .rememberMe(withDefaults())
//        // 对于REST API，通常禁用CSRF
//                .csrf(AbstractHttpConfigurer::disable);
//
//        return http.build();
//    }
//}
