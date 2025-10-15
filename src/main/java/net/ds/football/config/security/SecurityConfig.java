package net.ds.football.config.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.web.filter.CharacterEncodingFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Value("${Globals.fileStoreUriPath}")
    private String filepathuri;

    /**
     * security 설정
     */
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.headers(headers -> {
                    headers.frameOptions(frameOptions -> {
                        frameOptions.disable();
                    });
                })
                .authorizeHttpRequests(authorizeHttpRequests -> {
                    authorizeHttpRequests
                            .requestMatchers("/login","/login_proc","/loginFailure","/logout", "/resetPwd", "/resetPwd/proc", "/error").permitAll()
                            .anyRequest().authenticated();
                })
                .formLogin(formLogin -> {
                    formLogin.loginProcessingUrl("/login_proc")
                            .usernameParameter("userId")
                            .passwordParameter("userPw")
                            .successHandler(new CustomLoginSuccessHandler())
                            .failureHandler(new CustomLoginFailureHandler("/login"));
                })
                .exceptionHandling(exceptionHandling -> {
                    exceptionHandling.authenticationEntryPoint(new AjaxAuthenticationEntryPoint("/login"));
                })
                .logout(logout -> {
                    logout.logoutUrl("/logout")
                            .logoutSuccessUrl("/login")
                            .deleteCookies("JSESSIONID")
                            .invalidateHttpSession(true);
                })
                .sessionManagement(sessionManagement -> {
                    sessionManagement
                            .sessionFixation()
                            .changeSessionId()
                            .maximumSessions(100)
                            .maxSessionsPreventsLogin(true);
                })
                .csrf(csrf -> {
                    csrf.disable();
                })
                .addFilterBefore(new CharacterEncodingFilter(), CsrfFilter.class)
                .build();
    }

    /**
     * password 암호화
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    /**
     * Security 검증에서 resource/static 제외
     */
    @Bean
    WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring().requestMatchers(filepathuri + "/**", "/static/ClientUI/**", "/sm/**");
    }

}
