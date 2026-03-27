package com.grocery.controller;

import com.grocery.dto.GroceryItemDto;
import com.grocery.service.GroceryItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grocery-items")
public class GroceryItemController {

    private final GroceryItemService groceryItemService;

    public GroceryItemController(GroceryItemService groceryItemService) {
        this.groceryItemService = groceryItemService;
    }

    @PostMapping
    public ResponseEntity<GroceryItemDto.Response> create(@Valid @RequestBody GroceryItemDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(groceryItemService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<GroceryItemDto.Response>> findAll(@RequestParam(required = false) String category) {
        if (category != null) {
            return ResponseEntity.ok(groceryItemService.findByCategory(category));
        }
        return ResponseEntity.ok(groceryItemService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroceryItemDto.Response> findById(@PathVariable Long id) {
        return ResponseEntity.ok(groceryItemService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroceryItemDto.Response> update(@PathVariable Long id,
                                                           @Valid @RequestBody GroceryItemDto.Request request) {
        return ResponseEntity.ok(groceryItemService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        groceryItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
