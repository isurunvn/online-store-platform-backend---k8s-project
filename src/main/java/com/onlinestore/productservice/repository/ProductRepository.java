package com.onlinestore.productservice.repository;

import com.onlinestore.productservice.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    @org.springframework.data.jpa.repository.Query("select p from Product p where p.id = :id")
    java.util.Optional<Product> findByIdForUpdate(@org.springframework.data.repository.query.Param("id") Long id);

    @org.springframework.data.jpa.repository.Query("""
            select p from Product p
            where (:categoryId is null or p.category.id = :categoryId)
              and (lower(p.name) like lower(concat('%', :search, '%'))
                   or lower(coalesce(p.description, '')) like lower(concat('%', :search, '%')))
              and (:inStockOnly = false or p.stockQuantity > 0)
            """)
    Page<Product> browse(@org.springframework.data.repository.query.Param("search") String search,
                         @org.springframework.data.repository.query.Param("categoryId") Long categoryId,
                         @org.springframework.data.repository.query.Param("inStockOnly") boolean inStockOnly,
                         Pageable pageable);

    long countByCategoryId(Long categoryId);

    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
