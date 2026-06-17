package com.springsecurity.java.config;


import com.springsecurity.java.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

@Configuration
@RequiredArgsConstructor
public class AppConfig {

    private final JwtAuthenticationFilter jwtFilter;

    @Bean

    public SecurityFilterChain
    securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)
             .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
               .authorizeHttpRequests(auth ->
                        auth
  .requestMatchers("/api/auth/**").permitAll()


                                .requestMatchers(HttpMethod.GET, "/api/products/**")

                                .hasAnyRole("CUSTOMER", "ADMIN")

                             .requestMatchers(HttpMethod.POST, "/api/products/**")

                                .hasRole("ADMIN").requestMatchers(HttpMethod.PUT, "/api/products/**")

                                .hasRole("ADMIN").requestMatchers(HttpMethod.DELETE, "/api/products/**")

                                .hasRole("ADMIN")

                                .anyRequest()

                                .authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }

    @Bean

    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


}
