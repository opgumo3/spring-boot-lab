package com.example.springbase.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.context.annotation.Import;

/**
 * 환경 변수 출력 기능을 활성화하는 애노테이션
 * 이 애노테이션이 있으면 POJO 방식과 Spring 방식으로 환경 변수를 출력합니다.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Import(PrintEnvironmentVariableConfiguration.class)
public @interface EnablePrintEnvironmentVariable {
}
