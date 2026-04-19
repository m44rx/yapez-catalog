package com.pe.yapez_catalog.domain.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dimensions {
    private BigDecimal length;
    private BigDecimal width;
    private BigDecimal height;
}

