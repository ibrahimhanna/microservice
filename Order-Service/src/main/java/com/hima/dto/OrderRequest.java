package com.hima.dto;

import java.math.BigDecimal;
import java.util.List;

import com.hima.model.OrderLineItems;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
	
	
	private String orderNumber;
	private List<OrderLineItemsDTO> orderLineItemsDto; 
	
}
