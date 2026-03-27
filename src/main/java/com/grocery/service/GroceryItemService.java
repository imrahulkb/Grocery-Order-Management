package com.grocery.service;

import com.grocery.dto.GroceryItemDto;
import com.grocery.entity.GroceryItem;
import com.grocery.exception.ResourceNotFoundException;
import com.grocery.repository.GroceryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class GroceryItemService {

    private final GroceryItemRepository groceryItemRepository;

    public GroceryItemService(GroceryItemRepository groceryItemRepository) {
        this.groceryItemRepository = groceryItemRepository;
    }

    public GroceryItemDto.Response create(GroceryItemDto.Request request) {
        return toResponse(groceryItemRepository.save(toEntity(request)));
    }

    @Transactional(readOnly = true)
    public List<GroceryItemDto.Response> findAll() {
        return groceryItemRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GroceryItemDto.Response findById(Long id) {
        return toResponse(getItem(id));
    }

    @Transactional(readOnly = true)
    public List<GroceryItemDto.Response> findByCategory(String category) {
        return groceryItemRepository.findByCategory(category).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public GroceryItemDto.Response update(Long id, GroceryItemDto.Request request) {
        GroceryItem item = getItem(id);
        item.setName(request.getName());
        item.setCategory(request.getCategory());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        return toResponse(groceryItemRepository.save(item));
    }

    public void delete(Long id) {
        groceryItemRepository.delete(getItem(id));
    }

    public GroceryItem getItem(Long id) {
        return groceryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + id));
    }

    private GroceryItem toEntity(GroceryItemDto.Request request) {
        GroceryItem item = new GroceryItem();
        item.setName(request.getName());
        item.setCategory(request.getCategory());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        return item;
    }

    public GroceryItemDto.Response toResponse(GroceryItem item) {
        GroceryItemDto.Response response = new GroceryItemDto.Response();
        response.setId(item.getId());
        response.setName(item.getName());
        response.setCategory(item.getCategory());
        response.setPrice(item.getPrice());
        response.setQuantity(item.getQuantity());
        return response;
    }
}
