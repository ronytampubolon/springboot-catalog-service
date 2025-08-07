package com.ronytampubolon.catalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/catalog")
public class CatalogCtrl {
    @GetMapping("/item")
    public ResponseEntity<String> getCatalog() {
        return ResponseEntity.ok("Catalog");
    }
    @GetMapping("/item/{id}")
    public ResponseEntity<String> getCatalog(@PathVariable String id) {
        return ResponseEntity.ok("Catalog :"+id);
    }
}
