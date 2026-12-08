package com.onlinestore.productservice;

import com.onlinestore.productservice.entity.Category;
import com.onlinestore.productservice.exception.DuplicateResourceException;
import com.onlinestore.productservice.repository.CategoryRepository;
import com.onlinestore.productservice.repository.ProductRepository;
import com.onlinestore.productservice.service.CategoryServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CategoryDeletionTest {
    @Test void aCategoryWithProductsIsNotDeleted() {
        var categories = mock(CategoryRepository.class);
        var products = mock(ProductRepository.class);
        when(categories.findById(1L)).thenReturn(Optional.of(Category.builder().id(1L).name("Books").build()));
        when(products.countByCategoryId(1L)).thenReturn(2L);

        var service = new CategoryServiceImpl(categories, products);

        assertThrows(DuplicateResourceException.class, () -> service.deleteCategory(1L));
        verify(categories, never()).delete(any());
    }
}
