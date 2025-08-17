package com.bidurCake.Bakery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.config.ConfigDataLoaderContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BakeryApplication implements CommandLineRunner {
	@Autowired
	CakeBaker bake;

	public static void main(String[] args) {
		SpringApplication.run(BakeryApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		bake.bakeCake();
		bake.getFrosting();
		bake.getSyrup();
	}

}
