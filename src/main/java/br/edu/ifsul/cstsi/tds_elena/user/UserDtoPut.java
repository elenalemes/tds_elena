package br.edu.ifsul.cstsi.tds_elena.user;

import java.io.Serializable;

/**
 * DTO for {@link User} - usado no POST e PUT para receber os dados da requisição
 */
public record UserDtoPut(
        String username,
        String email
) implements Serializable {}