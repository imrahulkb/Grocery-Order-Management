package com.grocery.service;

import com.grocery.dto.GroceryItemDto;
import com.grocery.dto.OrderDto;
import com.grocery.entity.Customer;
import com.grocery.entity.GroceryItem;
import com.grocery.entity.Order;
import com.grocery.exception.ResourceNotFoundException;
import com.grocery.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final GroceryItemService groceryItemService;

    public OrderService(OrderRepository orderRepository,
                        CustomerService customerService,
                        GroceryItemService groceryItemService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.groceryItemService = groceryItemService;
    }

    public OrderDto.Response create(OrderDto.Request request) {
        Customer customer = customerService.getCustomer(request.getCustomerId());
        List<GroceryItem> items = request.getGroceryItemIds().stream()
                .map(groceryItemService::getItem)
                .collect(Collectors.toList());

        Order order = new Order();
        order.setCustomer(customer);
        order.setGroceryItems(items);
        order.setTotalPrice(calculateTotal(items));

        return toResponse(orderRepository.save(order));
    }

    @Transactional(readOnly = true)
    public List<OrderDto.Response> findAll() {
        return orderRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public OrderDto.Response findById(Long id) {
        return toResponse(getOrder(id));
    }

    @Transactional(readOnly = true)
    public List<OrderDto.Response> findByCustomerId(Long customerId) {
        customerService.getCustomer(customerId);
        return orderRepository.findByCustomerId(customerId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public OrderDto.Response update(Long id, OrderDto.Request request) {
        Order order = getOrder(id);
        Customer customer = customerService.getCustomer(request.getCustomerId());
        List<GroceryItem> items = request.getGroceryItemIds().stream()
                .map(groceryItemService::getItem)
                .collect(Collectors.toList());

        order.setCustomer(customer);
        order.setGroceryItems(items);
        order.setTotalPrice(calculateTotal(items));

        return toResponse(orderRepository.save(order));
    }

    public void delete(Long id) {
        orderRepository.delete(getOrder(id));
    }

    private Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    private BigDecimal calculateTotal(List<GroceryItem> items) {
        return items.stream()
                .map(item -> item.getPrice() != null ? item.getPrice() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private OrderDto.Response toResponse(Order order) {
        OrderDto.Response response = new OrderDto.Response();
        response.setId(order.getId());
        response.setCustomerId(order.getCustomer().getId());
        response.setCustomerName(order.getCustomer().getName());
        response.setOrderDate(order.getOrderDate());
        response.setTotalPrice(order.getTotalPrice());

        List<GroceryItemDto.Response> itemResponses = order.getGroceryItems().stream()
                .map(groceryItemService::toResponse)
                .collect(Collectors.toList());
        response.setGroceryItems(itemResponses);

        return response;
    }
}
