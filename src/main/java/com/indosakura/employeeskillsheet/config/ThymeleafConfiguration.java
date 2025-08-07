package com.indosakura.employeeskillsheet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.thymeleaf.spring5.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

/**
 * @author Minal
 *
 */

//@Configuration
//public class ThymeleafConfiguration {
//
//	 @Bean
//	    public ClassLoaderTemplateResolver emailTemplateResolver() {
//	        ClassLoaderTemplateResolver pdfTemplateResolver = new ClassLoaderTemplateResolver();
//	        pdfTemplateResolver.setPrefix("templates/");
//	        pdfTemplateResolver.setSuffix(".html");
//	        pdfTemplateResolver.setTemplateMode("HTML5");
//	        pdfTemplateResolver.setCharacterEncoding("UTF-8");
//	        pdfTemplateResolver.setOrder(1);
//	        return pdfTemplateResolver;
//	    }
//
//	}
@Configuration
public class ThymeleafConfiguration {

	 @Bean
	    public SpringResourceTemplateResolver emailTemplateResolver() {
			SpringResourceTemplateResolver pdfTemplateResolver = new SpringResourceTemplateResolver();

			pdfTemplateResolver.setPrefix("classpath:/templates/");
			pdfTemplateResolver.setSuffix(".html");
			pdfTemplateResolver.setTemplateMode("HTML5");
			pdfTemplateResolver.setCharacterEncoding("UTF-8");
			pdfTemplateResolver.setOrder(1);
			return pdfTemplateResolver;
		}

	}