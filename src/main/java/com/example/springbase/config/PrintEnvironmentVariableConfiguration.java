package com.example.springbase.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import com.example.springbase.application.EnvironmentPrinter;

import lombok.extern.slf4j.Slf4j;

/**
 * Spring Configuration 클래스
 * @EnablePrintEnvironmentVariable 애노테이션이 있을 때 자동으로 로드됩니다.
 */
@Slf4j
@Configuration
public class PrintEnvironmentVariableConfiguration {

	@Bean
	public CommandLineRunner printSpringEnvironment(Environment environment) {
		return args -> {
			log.info("=== Using Environment Bean ===");
			EnvironmentPrinter.printEnvironmentVariablesSpring(environment);
		};
	}
}
