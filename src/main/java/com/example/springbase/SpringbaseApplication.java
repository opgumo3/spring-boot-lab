package com.example.springbase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.springbase.config.EnablePrintEnvironmentVariable;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
@EnablePrintEnvironmentVariable
public class SpringbaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbaseApplication.class, args);
	}

}
