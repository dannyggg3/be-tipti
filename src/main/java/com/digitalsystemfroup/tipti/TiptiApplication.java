package com.digitalsystemfroup.tipti;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@SpringBootApplication
public class TiptiApplication {

    public static void main(final String[] args) {
        SpringApplication.run(TiptiApplication.class, args);
    }
    
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		// TODO Auto-generated method stub
		return builder.sources(TiptiApplication.class);
	}
    
    /**
	 * Config then access method  
	 */
	@SuppressWarnings("deprecation")
	@EnableWebSecurity
	@Configuration
	class WebSecurityConfig extends WebSecurityConfigurerAdapter {
		
		@Override
		protected void configure(HttpSecurity http) throws Exception {
			http.cors()
				.and()
				.csrf().disable()
				.addFilterAfter(new com.digitalsystemfroup.tipti.security.JWTAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class)
				.authorizeRequests()
				.antMatchers(HttpMethod.POST, "/api/usuarios/login").permitAll()
				.anyRequest().permitAll();
				
				//.anyRequest().authenticated();
		}
		
	}


}
