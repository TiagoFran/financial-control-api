package com.tiagofran.financialcontrolapi.dto;

import com.tiagofran.financialcontrolapi.entity.TipoMovimentacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record MovimentacaoRequestDTO(

        @NotBlank(message = "Descrição obrigatória.")
        String descricao,

        @NotNull(message = "Valor obrigatório.")
        @Positive(message = "Valor deve ser positivo.")
        BigDecimal valor,

        @NotBlank(message = "Tipo obrigatório.")
        TipoMovimentacao tipo
) {
}
