package br.edu.ifsul.cstsi.tds_elena.postagem;

import br.edu.ifsul.cstsi.tds_elena.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Postagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String conteudo;
    private LocalDateTime data_publicacao;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    //cada postagem pertence a um usuario
    //um usuario pode ter muitas postagens

}
