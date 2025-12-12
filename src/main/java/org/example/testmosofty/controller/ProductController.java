package org.example.testmosofty.controller;

import org.example.testmosofty.DTO.ProductDto;
import org.example.testmosofty.service.ProductService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired private ProductService productService;

    @PostMapping
    public ProductDto create(@RequestBody ProductDto dto) { return productService.create(dto); }

    @PutMapping("/{id}")
    public ProductDto update(@PathVariable Long id, @RequestBody ProductDto dto) { return productService.update(id, dto); }

    @GetMapping("/{id}")
    public ProductDto get(@PathVariable Long id) { return productService.get(id); }

    @GetMapping
    public List<ProductDto> list() { return productService.listAll(); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { productService.delete(id); }
}
