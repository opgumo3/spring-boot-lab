package com.example.springbase.application;

import java.util.Map;

import org.springframework.core.env.AbstractEnvironment;
import org.springframework.core.env.Environment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.PropertySource;

/**
 * 환경 변수와 Spring 프로퍼티를 출력하는 서비스
 */
public class EnvironmentPrinter {

	/**
	 * POJO 방식: System.getenv()를 사용하여 환경 변수 출력
	 */
	public static void printEnvironmentVariablesPOJO() {
		Map<String, String> env = System.getenv();
		System.out.println("Total environment variables: " + env.size());

		env.forEach((key, value) -> {
			// 민감한 정보는 일부만 표시
			if (isSensitiveKey(key)) {
				System.out.println(key + " = [PROTECTED]");
			} else {
				System.out.println(key + " = " + value);
			}
		});
	}

	/**
	 * Spring 방식: Environment Bean을 사용하여 환경 변수 및 프로퍼티 출력
	 */
	public static void printEnvironmentVariablesSpring(Environment environment) {
		System.out.println("Active Profiles: " + String.join(", ", environment.getActiveProfiles()));
		System.out.println("Default Profiles: " + String.join(", ", environment.getDefaultProfiles()));

		System.out.println("\nProperty Sources:");
		if (environment instanceof AbstractEnvironment) {
			AbstractEnvironment abstractEnv = (AbstractEnvironment) environment;
			for (PropertySource<?> propertySource : abstractEnv.getPropertySources()) {
				System.out.println("\n--- " + propertySource.getName() + " ---");

				if (propertySource instanceof MapPropertySource) {
					MapPropertySource mapPropertySource = (MapPropertySource) propertySource;
					String[] propertyNames = mapPropertySource.getPropertyNames();

					for (String key : propertyNames) {
						String value = environment.getProperty(key);
						if (isSensitiveKey(key)) {
							System.out.println(key + " = [PROTECTED]");
						} else {
							System.out.println(key + " = " + value);
						}
					}
				}
			}
		}

		// 특정 프로퍼티 예시
		System.out.println("\n=== 주요 애플리케이션 프로퍼티 ===");
		printProperty(environment, "spring.application.name");
		printProperty(environment, "server.port");
		printProperty(environment, "spring.profiles.active");
	}

	private static void printProperty(Environment environment, String key) {
		String value = environment.getProperty(key);
		if (value != null) {
			System.out.println(key + " = " + value);
		}
	}

	private static boolean isSensitiveKey(String key) {
		String lowerKey = key.toLowerCase();
		return lowerKey.contains("password") ||
		       lowerKey.contains("secret") ||
		       lowerKey.contains("key") ||
		       lowerKey.contains("token") ||
		       lowerKey.contains("credential");
	}

}
