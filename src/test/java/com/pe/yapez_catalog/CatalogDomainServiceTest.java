package com.pe.yapez_catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.pe.yapez_catalog.core.repository.CatalogDomainRepository;
import com.pe.yapez_catalog.core.service.CatalogDomainService;
import com.pe.yapez_catalog.domain.entity.CatalogDomainConfiguration;

@ExtendWith(MockitoExtension.class)
class CatalogDomainServiceTest {

    @Mock
    private CatalogDomainRepository catalogDomainRepository;

    @InjectMocks
    private CatalogDomainService catalogDomainService;

    @Test
    void getAllConfigurations_returnsPersistedConfigurations() {
        CatalogDomainConfiguration configuration = new CatalogDomainConfiguration();
        when(catalogDomainRepository.findAll()).thenReturn(List.of(configuration));

        assertThat(catalogDomainService.getAllConfigurations()).containsExactly(configuration);

        verify(catalogDomainRepository).findAll();
    }

    @Test
    void saveConfiguration_persistsAndReturnsConfiguration() {
        CatalogDomainConfiguration configuration = new CatalogDomainConfiguration();
        configuration.setId(3);
        configuration.setKey("catalog.enabled");
        configuration.setValue1("true");
        configuration.setValue2("storefront");
        configuration.setValue3("public");
        configuration.setDescription("Catalog availability");
        configuration.setIsActive(true);
        when(catalogDomainRepository.save(configuration)).thenReturn(configuration);

        assertThat(catalogDomainService.saveConfiguration(configuration)).isSameAs(configuration);
        assertThat(configuration.getId()).isEqualTo(3);
        assertThat(configuration.getKey()).isEqualTo("catalog.enabled");
        assertThat(configuration.getValue1()).isEqualTo("true");
        assertThat(configuration.getValue2()).isEqualTo("storefront");
        assertThat(configuration.getValue3()).isEqualTo("public");
        assertThat(configuration.getDescription()).isEqualTo("Catalog availability");
        assertThat(configuration.getIsActive()).isTrue();

        verify(catalogDomainRepository).save(configuration);
    }
}
