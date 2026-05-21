package br.edu.ifsul.cstsi.tds_elena.categoria;

import java.io.Serializable;

/**
 * DTO for {@link Categoria}
 */
public record CategoriaDto(Long id, String nome_categoria, String idade_indicada) implements Serializable {
    public CategoriaDto(Categoria categoria) {
        this(categoria.getId(), categoria.getNome_categoria(), categoria.getIdade_indicada());
    }
}