package kr.hhplus.be.server.product.controller;

import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import kr.hhplus.be.server.product.model.Product;
import org.springframework.web.bind.annotation.RequestMapping;
import kr.hhplus.be.server.product.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}