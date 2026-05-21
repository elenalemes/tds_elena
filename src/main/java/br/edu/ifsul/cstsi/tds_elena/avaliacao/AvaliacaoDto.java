package br.edu.ifsul.cstsi.tds_elena.avaliacao;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AvaliacaoDto {

    @NotNull(message = "O userId é obrigatório")
    private Long userId;

    @NotNull(message = "O jogoId é obrigatório")
    private Long jogoId;

    @Min(value = 1, message = "A nota mínima é 1")
    @Max(value = 5, message = "A nota máxima é 5")
    private int nota;

    private LocalDate data_avaliacao;

    // Construtor vazio necessário para o Spring desserializar o JSON do @RequestBody
    public AvaliacaoDto() {}

    // Construtor que converte Avaliacao -> AvaliacaoDto (usado nos GETs)
    public AvaliacaoDto(Avaliacao a) {
        this.userId = a.getId().getUserId();
        this.jogoId = a.getId().getJogoId();
        this.nota = a.getNota();
        this.data_avaliacao = a.getData_avaliacao();
    }
}