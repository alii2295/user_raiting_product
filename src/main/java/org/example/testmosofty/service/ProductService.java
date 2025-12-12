package org.example.testmosofty.service;

import org.example.testmosofty.DTO.ProductDto;
import org.example.testmosofty.mapper.ProductMapper;
import org.example.testmosofty.model.Product;
import org.example.testmosofty.repository.ProductRepository;
import org.example.testmosofty.repository.RatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired private ProductRepository productRepository;
    @Autowired private RatingRepository ratingRepository;

    public ProductDto create(ProductDto dto) {
        Product p = ProductMapper.toEntity(dto);
        Product saved = productRepository.save(p);
        Double avg = productRepository.findAverageRatingByProductId(saved.getId());
        return ProductMapper.toDto(saved, avg);
    }

    public ProductDto update(Long id, ProductDto dto) {
        Product p = productRepository.findById(id).orElseThrow();
        p.setName(dto.getName());
        p.setDescription(dto.getDescription());
        p.setPrice(dto.getPrice());
        Product saved = productRepository.save(p);
        Double avg = productRepository.findAverageRatingByProductId(saved.getId());
        return ProductMapper.toDto(saved, avg);
    }

    public void delete(Long id) { productRepository.deleteById(id); }

    public ProductDto get(Long id) {
        Product p = productRepository.findById(id).orElseThrow();
        Double avg = productRepository.findAverageRatingByProductId(id);
        return ProductMapper.toDto(p, avg);
    }

    public List<ProductDto> listAll() {
        return productRepository.findAll().stream()
                .map(p -> ProductMapper.toDto(p, productRepository.findAverageRatingByProductId(p.getId())))
                .collect(Collectors.toList());
    }

    public Long count() { return productRepository.count(); }
}
