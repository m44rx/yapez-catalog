package com.pe.yapez_catalog;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.pe.yapez_catalog.aplication.controller.CatalogDataSeeder;
import com.pe.yapez_catalog.core.service.CatalogDataSeederService;
import com.pe.yapez_catalog.core.service.CatalogDomainService;
import com.pe.yapez_catalog.domain.entity.CatalogDomainConfiguration;

@ExtendWith(MockitoExtension.class)
class CatalogDataSeederControllerTest {

    @Mock
    private CatalogDataSeederService seederService;

    @Mock
    private CatalogDomainService domainService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new CatalogDataSeeder(seederService, domainService)).build();
    }

    @Test
    void seedData_runsSeederAndReturnsSuccessMessage() throws Exception {
        mockMvc.perform(post("/api/v1/seeder/catalog-seeder"))
                .andExpect(status().isOk())
                .andExpect(content().string("Data seeding process completed successfully"));

        verify(seederService).seedData();
    }

    @Test
    void getWholeConfiguration_returnsConfigurationsAsJson() throws Exception {
        CatalogDomainConfiguration configuration = new CatalogDomainConfiguration();
        configuration.setKey("catalog.enabled");
        configuration.setValue1("true");
        when(domainService.getAllConfigurations()).thenReturn(List.of(configuration));

        mockMvc.perform(get("/api/v1/seeder/whole-configuration"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].key").value("catalog.enabled"))
                .andExpect(jsonPath("$[0].value1").value("true"));

        verify(domainService).getAllConfigurations();
    }

    @Test
    void saveConfiguration_passesRequestBodyToDomainService() throws Exception {
        mockMvc.perform(post("/api/v1/seeder/save-configuration")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"key\":\"catalog.enabled\",\"value1\":\"true\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));

        verify(domainService).saveConfiguration(org.mockito.ArgumentMatchers.argThat(configuration ->
                "catalog.enabled".equals(configuration.getKey()) && "true".equals(configuration.getValue1())));
    }
}
