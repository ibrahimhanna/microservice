package com.hima.service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;

import com.hima.dto.InventoryResponse;
import com.hima.dto.OrderLineItemsDTO;
import com.hima.dto.OrderRequest;
import com.hima.model.Order;
import com.hima.model.OrderLineItems;
import com.hima.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
	
	private final OrderRepository orderRepository;
	private final WebClient.Builder webClientBuilder;
	
	public void placeOrder(OrderRequest orderRequest) throws IllegalAccessException {
		
		Order order = new Order();
		order.setOrderNumber(UUID.randomUUID().toString());
		
		List<OrderLineItems> orderLinesItems = orderRequest.getOrderLineItemsDto().stream().map(orderLinesItemsDTO-> mapToDto(orderLinesItemsDTO)).toList();
		order.setOrderLineItems(orderLinesItems);
		
		
		List<String> skuCodes = orderLinesItems.stream().map(OrderLineItems::getSkuCode).toList();
		
		//microservice check order from inventory project		
		InventoryResponse[] inventoryResponseArray =webClientBuilder.build().get().uri("http://Inventory-Service/api/inventory",UriBuilder-> UriBuilder.queryParam("skuCodes", skuCodes).build()).retrieve()
		.bodyToMono(InventoryResponse[].class).block();
		
		Boolean allProductsInStock = Arrays.stream(inventoryResponseArray).allMatch(inv-> inv.isInStock());
		
		if(allProductsInStock) {
		   orderRepository.save(order);
		}	
		else {
			throw new IllegalAccessException("Order not in Stock");
		}
	}

	private OrderLineItems mapToDto(OrderLineItemsDTO orderLinesItemsDTO) {
		// TODO Auto-generated method stub
		OrderLineItems orderLineItems = new OrderLineItems();
		orderLineItems.setPrice(orderLinesItemsDTO.getPrice());
		orderLineItems.setQuantity(orderLinesItemsDTO.getQuantity());
		orderLineItems.setSkuCode(orderLinesItemsDTO.getSkuCode());
		return orderLineItems;
	}

}
