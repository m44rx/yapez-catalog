package com.pe.yapez_catalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(proxyBeanMethods = false)
public final class YapezCatalogApplication {

	private YapezCatalogApplication() {
	}

	public static void main(String[] args) {
		SpringApplication.run(YapezCatalogApplication.class, args);
	}

}
