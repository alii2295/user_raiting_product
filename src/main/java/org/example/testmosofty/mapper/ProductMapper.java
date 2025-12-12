package org.example.testmosofty.mapper;


import org.example.testmosofty.DTO.ProductDto;
import org.example.testmosofty.model.Product;

public class ProductMapper {
    public static ProductDto toDto(Product p, Double avgRating) {
        if (p == null) return null;
        ProductDto d = new ProductDto();
        d.setId(p.getId());
        d.setName(p.getName());
        d.setDescription(p.getDescription());
        d.setPrice(p.getPrice());
        d.setAverageRating(avgRating);
        return d;
    }

    public static Product toEntity(ProductDto d) {
        if (d == null) return null;
        Product p = new Product();
        p.setId(d.getId());
        p.setName(d.getName());
        p.setDescription(d.getDescription());
        p.setPrice(d.getPrice());
        return p;
    }
}
