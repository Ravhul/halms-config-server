package com.halms.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class HalmsConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(HalmsConfigServerApplication.class, args);
	}

}
