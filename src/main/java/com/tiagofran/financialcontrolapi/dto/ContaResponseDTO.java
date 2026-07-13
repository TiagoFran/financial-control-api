package com.tiagofran.financialcontrolapi.dto;

import java.math.BigDecimal;

public record ContaResponseDTO(

        Long id,
        String nome,
        BigDecimal saldo,
        BigDecimal limite
) {
}
