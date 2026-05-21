package br.edu.ifsul.cstsi.tds_elena.avaliacao;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * DTO for {@link Avaliacao} - usado no POST e PUT para receber os dados da requisição
 */
public record AvaliacaoDtoPut(

        @NotNull(message = "O userId é obrigatório")
        Long userId,

        @NotNull(message = "O jogoId é obrigatório")
        Long jogoId,

        @Min(value = 1, message = "A nota mínima é 1")
        @Max(value = 5, message = "A nota máxima é 5")
        int nota,

        LocalDate data_avaliacao
) {}