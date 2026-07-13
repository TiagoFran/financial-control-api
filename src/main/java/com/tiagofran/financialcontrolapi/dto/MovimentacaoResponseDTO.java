package com.tiagofran.financialcontrolapi.dto;

import com.tiagofran.financialcontrolapi.entity.TipoMovimentacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimentacaoResponseDTO(

        Long id,
        String descricao,
        BigDecimal valor,
        LocalDateTime data,
        TipoMovimentacao tipo
) {
}
