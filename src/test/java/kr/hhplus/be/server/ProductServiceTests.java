package kr.hhplus.be.server;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import kr.hhplus.be.server.product.model.Product;
import kr.hhplus.be.server.product.repository.ProductRepository;
import kr.hhplus.be.server.product.service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTests {
    @Mock
    private ProductRepository productRepository;
    
    @InjectMocks
    private ProductService productService;

    @Test
    public void givenNothing_whenGetAllProducts_thenReturnProductList() {
        // GIVEN
        List<Product> mockProducts = List.of(
            new Product(1L, "Product1", 1000L, 10L),
            new Product(2L, "Product2", 2000L, 20L)
        );

        // WHEN
        when(productRepository.findAll()).thenReturn(mockProducts);

        // THEN
        List<Product> products = productService.getAllProducts();
        assertEquals(mockProducts, products);
    }

    @Test
    public void givenProductId_whenGetProductById_thenReturnProduct() {
        // GIVEN
        Long productId = 1L;
        Product mockProduct = new Product(productId, "Product1", 1000L, 10L);

        // WHEN
        when(productRepository.findById(productId)).thenReturn(java.util.Optional.of(mockProduct));

        // THEN
        Product product = productService.getProductById(productId);
        assertEquals(mockProduct, product);
    }

    @Test
    public void givenInvalidProductId_whenGetProductById_thenReturnNull() {
        // GIVEN
        Long invalidProductId = 99L;

        // WHEN
        when(productRepository.findById(invalidProductId)).thenReturn(java.util.Optional.empty());

        // THEN
        assertThrows(IllegalArgumentException.class, () -> {
            productService.getProductById(invalidProductId);
        });
    }

    @Test
    public void givenProductIdAndAmount_whenSubstractStock_thenReturnUpdatedProduct() {
        // GIVEN
        Long productId = 1L;
        Long initialStock = 10L;
        Long amountToSubtract = 2L;
        Product mockProduct = new Product(productId, "Product1", 1000L, initialStock);

        // WHEN
        when(productRepository.findById(productId)).thenReturn(java.util.Optional.of(mockProduct));

        // THEN
        Product updatedProduct = productService.substractStock(productId, amountToSubtract);
        assertEquals(initialStock - amountToSubtract, updatedProduct.getStock().longValue());
    }

}