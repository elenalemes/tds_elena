package br.edu.ifsul.cstsi.tds_elena.jogo;

import java.io.Serializable;

/**
 * DTO for {@link Jogo} - usado no POST e PUT para receber os dados da requisição
 */
public record JogoDtoPut(
        String titulo,
        String descricao,
        String jogo,
        String imagem
) implements Serializable {}