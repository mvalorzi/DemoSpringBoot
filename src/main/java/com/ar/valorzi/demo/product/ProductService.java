package com.ar.valorzi.demo.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> listProducts() {
        return this.productRepository.findAll();
    }

    public ResponseEntity<Object> addProduct(Product product) {
    Optional<Product> res = productRepository.findProductByName(product.getName());
    HashMap<String, Object> datos = new HashMap<>();
    if (res.isPresent()) {
        datos.put("error", true);
        datos.put("message", "Ya existe un producto con ese nombre");
        return new ResponseEntity<>(datos, HttpStatus.CREATED);
        }
    productRepository.save(product);
        datos.put("data", product);
        datos.put("message", "Se agregó con éxito");
    return new ResponseEntity<>(datos, HttpStatus.CREATED);
    }

    public ResponseEntity<Object> updateProduct(Product product) {
        Optional<Product> res = productRepository.findProductById(product.getId());
        HashMap<String, Object> datos = new HashMap<>();
        if (!res.isPresent()) {
            datos.put("error", true);
            datos.put("message", "No se encontró el producto");
            return new ResponseEntity<>(datos, HttpStatus.UNPROCESSABLE_ENTITY);
        }
        productRepository.save(product);
        datos.put("data", product);
        datos.put("message", "Se actualizó con éxito");
        return new ResponseEntity<>(datos, HttpStatus.OK);
    }

    public ResponseEntity<Object> deleteProduct(Long id) {
        Optional<Product> product = productRepository.findProductById(id);
        HashMap<String, Object> datos = new HashMap<>();
        if (!product.isPresent()) {
            datos.put("error", true);
            datos.put("message", "No se encontró el producto");
            return new ResponseEntity<>(datos, HttpStatus.UNPROCESSABLE_ENTITY);
        }
        productRepository.deleteById(id);
        datos.put("data", product);
        datos.put("message", "Se eliminó el producto");
        return new ResponseEntity<>(datos, HttpStatus.OK);
    }

    public ResponseEntity<Object> getProduct(Long id) {
        Optional<Product> product = productRepository.findProductById(id);
        HashMap<String, Object> datos = new HashMap<>();
        if (!product.isPresent()) {
            datos.put("error", true);
            datos.put("message", "No se encontró el producto");
            return new ResponseEntity<>(datos, HttpStatus.UNPROCESSABLE_ENTITY);
        }
        datos.put("data", product);
        return new ResponseEntity<>(datos, HttpStatus.OK);
    }
}
