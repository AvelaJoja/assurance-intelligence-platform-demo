package com.assurance.platform.security;

import com.vaadin.flow.spring.security.VaadinWebSecurity;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig extends VaadinWebSecurity {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    InMemoryUserDetailsManager users(PasswordEncoder encoder) {
        String p = encoder.encode("Demo123!");
        return new InMemoryUserDetailsManager(
            User.withUsername("owner@demo.local").password(p).roles("OWNER").build(),
            User.withUsername("admin@demo.local").password(p).roles("PLATFORM_ADMIN").build(),
            User.withUsername("assurance@demo.local").password(p).roles("ASSURANCE_ADMIN").build(),
            User.withUsername("manager@demo.local").password(p).roles("AUDIT_MANAGER").build(),
            User.withUsername("auditor@demo.local").password(p).roles("AUDITOR").build(),
            User.withUsername("investigator@demo.local").password(p).roles("INVESTIGATOR").build(),
            User.withUsername("management@demo.local").password(p).roles("MANAGEMENT").build(),
            User.withUsername("data@demo.local").password(p).roles("DATA_ENGINEER").build(),
            User.withUsername("security@demo.local").password(p).roles("SECURITY_ADMIN").build(),
            User.withUsername("readonly@demo.local").password(p).roles("READ_ONLY").build()
        );
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.ignoringRequestMatchers("/login"))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/actuator/health", "/images/**").permitAll()
                .anyRequest().authenticated())
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll())
            .logout(logout -> logout.logoutSuccessUrl("/login?logout"));

        setLoginView(http, com.assurance.platform.ui.LoginView.class);
    }
}
