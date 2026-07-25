package com.zhukovskiy.lib;

import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerState;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibApplication {

	public static void main(String[] args) {
        SpringApplication.run(LibApplication.class, args);
	}

}
