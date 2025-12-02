    package com.ar.valorzi.demo.product;

    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping(path = "api/v1/products")
    public class ProductController {
        private final ProductService productService;

        public ProductController(ProductService productService) {
            this.productService = productService;
        }

        @GetMapping(path = "")
        public List<Product> listProducts() {
            return productService.listProducts();
        }

        @PostMapping
        public ResponseEntity<Object> addProduct(@RequestBody Product product) {
            return this.productService.addProduct(product);
        }

        @PutMapping
        public ResponseEntity<Object> updateProduct(@RequestBody Product product) {
            return this.productService.updateProduct(product);
        }

        @DeleteMapping(path = "{productId}")
        public ResponseEntity<Object> deleteProduct(@PathVariable("productId")  Long id) {
            return this.productService.deleteProduct(id);
        }

        @GetMapping(path = "{productId}")
        public ResponseEntity<Object> getProduct(@PathVariable("productId")  Long id) {
            return this.productService.getProduct(id);
        }

    }
