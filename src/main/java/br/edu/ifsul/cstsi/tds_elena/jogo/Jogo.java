package br.edu.ifsul.cstsi.tds_elena.jogo;

import br.edu.ifsul.cstsi.tds_elena.avaliacao.Avaliacao;
import br.edu.ifsul.cstsi.tds_elena.categoria.Categoria;
import br.edu.ifsul.cstsi.tds_elena.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;
    private String descricao;
    private String jogo;
    private String imagem;

    //@ManyToOne
    //@JoinColumn(name = "user_id")
    //private User user;
    //jogo não pertence a user, user não pertence a jogo. eles se relacionam através de avaliacao

    @ManyToMany(mappedBy = "jogos")
    private List<Categoria> categorias;
    //um jogo pode ter varias categorias e uma categoria pode pertencer a varios jogos

  //  @ManyToMany(mappedBy = "jogos")
   // private List<Habilidade> habilidades;

    @OneToMany(mappedBy = "jogo", cascade = CascadeType.ALL)
    private List<Avaliacao> avaliacoes;
    //um jogo pode ter varias avaliações mas cada avaliação pertence a um jogo

    //favorita
    @ManyToMany(mappedBy = "jogos",fetch = FetchType.LAZY)
    private List<User> users;

}
