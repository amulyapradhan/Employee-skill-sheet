package com.indosakura.employeeskillsheet.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {
	protected void configure(HttpSecurity http) throws Exception {
		http.cors().and().csrf().disable().authorizeRequests().antMatchers("/users").authenticated().and().formLogin()
				.loginPage("/logins").usernameParameter("employee_ID").passwordParameter("password")
				.defaultSuccessUrl("/login_success").permitAll().and().logout().logoutSuccessUrl("/").permitAll().and()
				.logout().logoutSuccessUrl("/").permitAll();
	}
}
