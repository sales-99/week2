package kr.hhplus.be.server.product.service;

import org.springframework.stereotype.Service;
import kr.hhplus.be.server.product.repository.ProductRepository;
import kr.hhplus.be.server.product.model.Product;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
       return productRepository.findAll();
    } 

    public Product getProductById(Long id) {
       return productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    public Product substractStock(Long productId, Long amount) {
        Product product = getProductById(productId);
        product.subtractStock(amount);
        return product;
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
}