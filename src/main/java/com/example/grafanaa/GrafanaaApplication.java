package com.example.grafanaa;

import com.example.grafanaa.service.Services;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class GrafanaaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx =
				SpringApplication.run(GrafanaaApplication.class, args);

		Services services = ctx.getBean(Services.class); // <-- Spring’dan oling
		services.start();
	}


}
