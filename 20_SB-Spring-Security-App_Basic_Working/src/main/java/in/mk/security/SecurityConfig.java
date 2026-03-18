package in.mk.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	 @Bean
//	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    public SecurityFilterChain myCustomSecurityFilter(HttpSecurity http) throws Exception {
		 
		 System.out.println("[SecurityConfig] :: securityFilterChain : ");

	        http
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/contact").permitAll()  // Public endpoint
	                .requestMatchers("/hi", "/hello").authenticated() // Secure endpoints
	                .anyRequest().permitAll()
	            )
//	            .httpBasic() // Enable basic authentication
	            .formLogin() // Optional: enable login form
	            .and()
	            .csrf().disable(); // Disable CSRF for simplicity (not recommended for production)
	        
	        return http.build();
	    }

}
