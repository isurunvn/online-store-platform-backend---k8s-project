package com.onlinestore.orderservice;

import com.onlinestore.orderservice.entity.Order;
import com.onlinestore.orderservice.entity.OrderItem;
import com.onlinestore.orderservice.entity.OrderStatus;
import com.onlinestore.orderservice.exception.InvalidOrderStateException;
import com.onlinestore.orderservice.exception.ResourceNotFoundException;
import com.onlinestore.orderservice.publisher.OrderEventPublisher;
import com.onlinestore.orderservice.repository.OrderRepository;
import com.onlinestore.orderservice.service.OrderServiceImpl;
import com.onlinestore.productservice.service.ProductService;
import com.onlinestore.userservice.service.UserService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderLifecycleTest {
    private final OrderRepository orders = mock(OrderRepository.class);
    private final ProductService products = mock(ProductService.class);
    private final OrderServiceImpl service =
            new OrderServiceImpl(orders, mock(UserService.class), products, mock(OrderEventPublisher.class));

    private void existing(OrderStatus status) {
        Order order = Order.builder().id(1L).userId("alice").orderStatus(status).build();
        order.addOrderItem(OrderItem.builder().productId(7L).quantity(3).build());
        when(orders.findByIdForUpdate(1L)).thenReturn(Optional.of(order));
    }

    @Test void cancellingReturnsTheStock() {
        existing(OrderStatus.PENDING);
        assertEquals(OrderStatus.CANCELLED, service.cancelOrder(1L, "alice").getOrderStatus());
        verify(products).restock(7L, 3);
    }

    @Test void customersCannotCancelSomeoneElsesOrder() {
        existing(OrderStatus.PENDING);
        assertThrows(ResourceNotFoundException.class, () -> service.cancelOrder(1L, "mallory"));
        verifyNoInteractions(products);
    }

    @Test void shippedOrdersCannotBeCancelled() {
        existing(OrderStatus.SHIPPED);
        assertThrows(InvalidOrderStateException.class, () -> service.cancelOrder(1L, "alice"));
        verifyNoInteractions(products);
    }

    @Test void statusCannotSkipSteps() {
        existing(OrderStatus.PENDING);
        assertThrows(InvalidOrderStateException.class, () -> service.updateStatus(1L, OrderStatus.DELIVERED));
    }
}
