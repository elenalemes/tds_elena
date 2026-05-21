package br.edu.ifsul.cstsi.tds_elena.categoria;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@RepositoryRestResource(exported = false)
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
   // List<Categoria> findByNome_categoriaStartingWith(String nome_categoria);
   @Query("SELECT c FROM Categoria c WHERE c.nome_categoria LIKE :nome%")
   List<Categoria> findByNomeCategoria(@Param("nome") String nome);
}