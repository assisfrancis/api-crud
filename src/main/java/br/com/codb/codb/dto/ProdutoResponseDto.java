package br.com.codb.codb.dto;

import java.math.BigDecimal;

public record ProdutoResponseDto(
        Long id,
        String sku,
        String descricao,
        Long quantidade,
        BigDecimal valorUnitario,
        BigDecimal valorTotal
) {}

/******************************************************************* */
/*
import java.math.BigDecimal;

public record ProdutoResponseDto(
        Long id,
        String sku,
        String descricao,
        Long quantidade,
        BigDecimal valorUnitario,
        BigDecimal valorTotal
) {}

*/
/********************************************************************* */
