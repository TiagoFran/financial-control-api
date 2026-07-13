package com.tiagofran.financialcontrolapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ContaRequestDTO(

        @NotBlank(message = "Nome Obrigatório,")
        String nome,

        @NotNull(message = "Limite Obrigatório,")
        @Positive(message = "O limite deve ser positivo.")
        BigDecimal limite
) {
}
