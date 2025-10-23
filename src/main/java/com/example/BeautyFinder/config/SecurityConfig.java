package com.example.BeautyFinder.config; // Proveri da li je tvoj paket 'com.example.BeautyFinder.config'

import com.example.BeautyFinder.service.KorisnikService;
import jakarta.servlet.DispatcherType; // <-- VAŽAN IMPORT
import jakarta.servlet.DispatcherType;

import org.apache.tomcat.util.net.DispatchType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private KorisnikService korisnikService;

	@Bean
	DaoAuthenticationProvider authenticationProvider(PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(korisnikService);
		authProvider.setPasswordEncoder(passwordEncoder);
		return authProvider;
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http, DaoAuthenticationProvider authenticationProvider)
			throws Exception {
		http.authorizeHttpRequests(authorize -> authorize

				.dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()

				.requestMatchers("/", "/home", "/registracija", "/login", "/saloni", // Lista salona
						"/salon/**", // Detalji salona (npr. /salon/5)
						"/css/**", // Dozvoljavamo pristup CSS/JS/Slikama
						"/js/**", "/images/**")
				.permitAll()

				.requestMatchers("/moj-profil", "/recenzija/dodaj/**" // Dodavanje recenzije
				).hasAnyRole("KORISNIK", "ADMIN") // I korisnik i admin mogu ovo

				.requestMatchers("/admin/**").hasRole("ADMIN")

				.anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login").loginProcessingUrl("/login-process")
						.defaultSuccessUrl("/home", true).failureUrl("/login?error=true").permitAll())
				.logout(logout -> logout.logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
						.logoutSuccessUrl("/login?logout=true").invalidateHttpSession(true).deleteCookies("JSESSIONID")
						.permitAll())
				.authenticationProvider(authenticationProvider);

		return http.build();
	}
}