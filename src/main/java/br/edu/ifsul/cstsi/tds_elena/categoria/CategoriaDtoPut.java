package br.edu.ifsul.cstsi.tds_elena.categoria;

import java.io.Serializable;

/**
 * DTO for {@link Categoria} - usado no POST e PUT para receber os dados da requisição
 */
public record CategoriaDtoPut(
        String nome_categoria,
        String idade_indicada
) implements Serializable {}