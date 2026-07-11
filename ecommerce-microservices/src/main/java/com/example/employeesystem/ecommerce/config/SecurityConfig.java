@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    JwtAuthenticationFilter filter;

    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain security(HttpSecurity http)
            throws Exception{

        http.csrf(csrf->csrf.disable());

        http.authorizeHttpRequests(auth->auth

                .requestMatchers(
                        "/auth/register",
                        "/auth/login")
                .permitAll()

                .requestMatchers("/admin/**")
                .hasRole("ADMIN")

                .requestMatchers("/customer/**")
                .hasAnyRole("CUSTOMER","ADMIN")

                .anyRequest()
                .authenticated()

        );

        http.sessionManagement(session->
                session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS));

        http.addFilterBefore(filter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}