package org.example.testmosofty.controller;

import org.example.testmosofty.service.ProductService;
import org.example.testmosofty.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/stats")
public class StatsController {
    @Autowired
    private ProductService productService;
    @Autowired private UserService userService;

    @GetMapping("/overview")
    public Map<String, Object> overview() {
        return Map.of(
                "productCount", productService.count(),
                "userCount", userService.count()
        );
    }
}