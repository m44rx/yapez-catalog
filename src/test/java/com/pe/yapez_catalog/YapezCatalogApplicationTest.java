package com.pe.yapez_catalog;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

class YapezCatalogApplicationTest {

    @Test
    void mainDelegatesToSpringApplication() {
        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            YapezCatalogApplication.main(new String[0]);

            springApplication.verify(() -> SpringApplication.run(YapezCatalogApplication.class, new String[0]));
        }
    }
}
