package com.stationery.requestservice.client;

import com.stationery.requestservice.dto.InventoryItemDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Feign client for calling inventory-service.
 * "inventory-service" must match spring.application.name in that service —
 * Eureka resolves the actual host/port behind the scenes.
 */
@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/api/inventory/items/{id}")
    InventoryItemDto getItemById(@PathVariable("id") Long id);

    @PutMapping("/api/inventory/items/{id}/deduct")
    Boolean deductQuantity(@PathVariable("id") Long id,
                            @RequestParam("quantity") Integer quantity);
}