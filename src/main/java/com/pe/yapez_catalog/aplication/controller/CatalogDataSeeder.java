package com.pe.yapez_catalog.aplication.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pe.yapez_catalog.core.service.CatalogDataSeederService;
import com.pe.yapez_catalog.core.service.CatalogDomainService;
import com.pe.yapez_catalog.domain.entity.CatalogDomainConfiguration;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Slf4j
@RestController
@RequestMapping("/api/v1/seeder")
@RequiredArgsConstructor
public class CatalogDataSeeder {

    private final CatalogDataSeederService catalogDataSeederService;
    private final CatalogDomainService catalogDomainService;
    @PostMapping("/catalog-seeder")
    public ResponseEntity<String> seedData() {
        log.info("Request received to seed catalog data");
        catalogDataSeederService.seedData();
        return ResponseEntity.ok("Data seeding process completed successfully");
    }

    @GetMapping("/whole-configuration")
    public ResponseEntity<List<CatalogDomainConfiguration>> getWholeConfiguration() {
        return ResponseEntity.ok(catalogDomainService.getAllConfigurations());
    }

    @PostMapping("/save-configuration")
    public ResponseEntity<?> saveConfigurationDomain(@RequestBody CatalogDomainConfiguration domainConfiguration) {
        catalogDomainService.saveConfiguration(domainConfiguration);
        return ResponseEntity.ok().build();
    }

}
