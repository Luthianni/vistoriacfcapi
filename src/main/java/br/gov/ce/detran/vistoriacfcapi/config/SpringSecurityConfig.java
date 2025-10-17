package br.gov.ce.detran.vistoriacfcapi.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import br.gov.ce.detran.vistoriacfcapi.jwt.JwtAuthenticationEntryPoint;
import br.gov.ce.detran.vistoriacfcapi.jwt.JwtAuthorizationFilter;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;
@Slf4j
@EnableMethodSecurity
@EnableWebMvc
@Configuration
public class SpringSecurityConfig {

        private static final String[] DOCUMENTATION_OPENAPI = {
                        "/docs/index.html",
                        "/docs-vistoriacfcapi.html", "/docs-vistoriacfcapi/**",
                        "/v3/api-docs/**",
                        "/swagger-ui-custom.html", "/swagger-ui.html", "/swagger-ui/**",
                        "/**.html", "/webjars/**", "/configuration/**", "swagger-resources/**"
        };

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            log.info("Iniciando Filter Chain");
                return http
                                .csrf(csrf -> csrf.disable())
                                .formLogin(form -> form.disable())
                                .httpBasic(basic -> basic.disable())
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers(HttpMethod.POST, "/api/v1/auth").permitAll()
                                                .requestMatchers(HttpMethod.POST, "/api/v1/usuarios").permitAll()
                                                .requestMatchers(HttpMethod.POST, "/api/v1/profile").authenticated()
                                                .requestMatchers(HttpMethod.GET, "/api/v1/profile").authenticated()
                                                .requestMatchers(HttpMethod.POST, "/api/v1/validateToken").permitAll()
                                                .requestMatchers(HttpMethod.POST, "/api/v1/agendamento").authenticated()
                                                .requestMatchers(HttpMethod.GET, "/api/v1/agendamento").authenticated()
                                                .requestMatchers(HttpMethod.GET, "/api/v1/{id}").authenticated()
                                                .requestMatchers(HttpMethod.GET, "/api/v1/centroFormacaoCondutores")
                                                .authenticated()
                                                .requestMatchers(HttpMethod.POST, "/api/v1/centroFormacaoCondutores")
                                                .authenticated()
                                                .requestMatchers(HttpMethod.POST, "/api/v1/vistorias").authenticated()
                                                .requestMatchers(HttpMethod.GET, "/api/v1/vistorias").authenticated()
                                                .requestMatchers(DOCUMENTATION_OPENAPI).permitAll()
                                                .anyRequest().authenticated())
                                .sessionManagement(
                                                session -> session
                                                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                                .addFilterBefore(
                                                jwtAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class)
                                .exceptionHandling(ex -> ex

                                                .authenticationEntryPoint(new JwtAuthenticationEntryPoint()))

                                .build();


        }

        @Bean
        public JwtAuthorizationFilter jwtAuthorizationFilter() {
            log.info("Iniciando JwtAuthorizationFilter");
                return new JwtAuthorizationFilter();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
                        throws Exception {
                return authenticationConfiguration.getAuthenticationManager();
        }
}
