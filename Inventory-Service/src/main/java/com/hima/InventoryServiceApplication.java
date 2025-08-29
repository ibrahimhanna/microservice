package com.hima;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import com.hima.model.Inventory;
import com.hima.repository.InventoryRepository;

@SpringBootApplication
@EnableDiscoveryClient
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
	
	
	@Bean
	public CommandLineRunner loadData(InventoryRepository inventoryRepository) {
		return args-> {
			Inventory inventory = new Inventory();
			inventory.setQuantity(5);
			inventory.setSkuCode("Iphone1");
			
			Inventory inventory2 = new Inventory();
			inventory2.setQuantity(0);
			inventory2.setSkuCode("Iphone2");
			
			inventoryRepository.save(inventory);
			inventoryRepository.save(inventory2);
			
		};
	}

}
