package com.pe.yapez_catalog.core.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import com.pe.yapez_catalog.core.repository.CatalogDomainRepository;
import com.pe.yapez_catalog.domain.entity.CatalogDomainConfiguration;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CatalogDomainService {

    private final CatalogDomainRepository catalogDomainRepository;

    @Cacheable(value = "configurations", key = "'allCatalogDomainConfigurations'", unless = "#result == null or #result.isEmpty()")
    public List<CatalogDomainConfiguration> getAllConfigurations() {
        log.info("[CACHE-MISS] Buscando todas las configuraciones de dominio en PostgreSQL.");
        return catalogDomainRepository.findAll();
    }

    @CacheEvict(value = "configurations", key = "'allCatalogDomainConfigurations'")
    public CatalogDomainConfiguration saveConfiguration(CatalogDomainConfiguration configuration) {
        log.info("Guardando nueva configuración en BD y limpiando caché de Redis.");
        return catalogDomainRepository.save(configuration);
    }

}
