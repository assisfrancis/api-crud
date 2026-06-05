package br.com.codb.codb.dto;

import java.math.BigDecimal;

public record ProdutoRequestDto(
        String sku,
        String descricao,
        Long quantidade,
        BigDecimal valorUnitario
) {}
/************************************************************ */
/* dtos ideais
  import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRequestDto(

        @NotBlank
        String sku,

        @NotBlank
        String descricao,

        @NotNull
        @Positive
        Long quantidade,

        @NotNull
        @Positive
        BigDecimal valorUnitario
) {}

*/
/******************************************************** */
/*
public record ProdutoRequestDto(
        Long id,
        String sku,
        String descricao,
        Long quantidade,
        BigDecimal valorUnitario,
        BigDecimal valorTotal
) {}
*/