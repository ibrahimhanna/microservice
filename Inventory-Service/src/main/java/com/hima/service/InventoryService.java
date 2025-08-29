package com.hima.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hima.dto.InventoryResponse;
import com.hima.repository.InventoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryService {

	private final InventoryRepository inventoryRepository;
	
	@Transactional(readOnly = true)
	public List<InventoryResponse> isInStock(List<String> skuCodes) {
		return inventoryRepository.findBySkuCodeIn(skuCodes).stream().map(inventory -> {
			return InventoryResponse.builder().skuCode(inventory.getSkuCode()).inStock(inventory.getQuantity()>0).build();
		}).toList();
	}
		
	
	
	
}
