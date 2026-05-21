package br.edu.ifsul.cstsi.tds_elena.categoria;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/categorias")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDto>> findAll() {
        return ResponseEntity.ok(categoriaRepository.findAll()
                .stream().map(CategoriaDto::new).toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> findById(@PathVariable Long id) {
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        if (categoria.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new CategoriaDto(categoria.get()));
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<CategoriaDto>> findByNome(@PathVariable String nome) {
        List<Categoria> categorias = categoriaRepository.findByNomeCategoria(nome);

        if (categorias.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(categorias.stream().map(CategoriaDto::new).toList());
    }

    @PostMapping
    public ResponseEntity<CategoriaDto> insert(@RequestBody CategoriaDtoPut dto, UriComponentsBuilder uriBuilder) {
        Categoria categoria = new Categoria();
        categoria.setNome_categoria(dto.nome_categoria());
        categoria.setIdade_indicada(dto.idade_indicada());

        Categoria saved = categoriaRepository.save(categoria);

        URI location = uriBuilder.path("/api/v1/categorias/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(new CategoriaDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDto> update(@PathVariable Long id, @RequestBody CategoriaDtoPut dto) {
        Optional<Categoria> optional = categoriaRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Categoria categoria = optional.get();
        categoria.setNome_categoria(dto.nome_categoria());
        categoria.setIdade_indicada(dto.idade_indicada());

        Categoria updated = categoriaRepository.save(categoria);
        return ResponseEntity.ok(new CategoriaDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!categoriaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        categoriaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}