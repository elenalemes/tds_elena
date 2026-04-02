package br.edu.ifsul.cstsi.tds_elena.categoria;

import br.edu.ifsul.cstsi.tds_elena.jogo.Jogo;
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
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome_categoria;
    private String idade_indicada;

    //um jogo pode pertencer a mais de uma categoria
    //uma categoria pode pertencer a mais de um jogo

    //tabela intermediária categoria_jogo
    @ManyToMany
    @JoinTable(
            name = "categoria_jogo",
            joinColumns = @JoinColumn(name = "categoria_id"),
            inverseJoinColumns = @JoinColumn(name = "jogo_id")
    )
    private List<Jogo> jogos;

}
