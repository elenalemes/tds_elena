package br.edu.ifsul.cstsi.tds_elena.postagem;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link Postagem} - usado no POST para receber os dados da requisição
 */
public record PostagemDtoPut(String titulo, String conteudo, LocalDateTime data_publicacao, Long UserId) implements Serializable {
}