package br.edu.ifsul.cstsi.tds_elena.postagem;

import br.edu.ifsul.cstsi.tds_elena.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/postagens")
public class PostagemController {

    private final PostagemRepository postagemRepository;
    private final UserRepository userRepository;


    public PostagemController(PostagemRepository postagemRepository, UserRepository userRepository) {
        this.postagemRepository = postagemRepository;
        this.userRepository = userRepository;
    }

    // -----------------------------------------------------------------------
    // GET /api/v1/postagens
    // Retorna todas as postagens
    // -----------------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<PostagemDto>> findAll() {
        return ResponseEntity.ok(
                postagemRepository.findAll().stream()
                        .map(PostagemDto::new)
                        .toList()
        );
    }

    // -----------------------------------------------------------------------
    // GET /api/v1/postagens/{id}
    // Retorna uma postagem pelo id
    // -----------------------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<PostagemDto> findById(@PathVariable Long id) {
        Optional<Postagem> postagem = postagemRepository.findById(id);
        if (postagem.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new PostagemDto(postagem.get()));
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Postagem>> findByNome(@PathVariable String nome) {
        Optional<List<Postagem>> postagens = postagemRepository.findByTitulo(nome);
        if (postagens.isEmpty() || postagens.get().isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(postagens.get());
    }

    @PostMapping
    public ResponseEntity<URI> save(@RequestBody PostagemDtoPut postagemDto, UriComponentsBuilder uriBuilder){
        Postagem postagem = new Postagem();
        postagem.setTitulo(postagemDto.titulo());
        postagem.setConteudo(postagemDto.conteudo());
        postagem.setData_publicacao(postagemDto.data_publicacao());
        
        if (postagemDto.UserId() != null) {
            userRepository.findById(postagemDto.UserId()).ifPresent(postagem::setUser);
        }

        var p = postagemRepository.save(postagem);

        var location = uriBuilder.path("api/v1/postagens/{id}").buildAndExpand(p.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostagemDto> update(@PathVariable Long id, @RequestBody PostagemDtoPut dto){
        Optional<Postagem> optional = postagemRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Postagem postagem = optional.get();
        postagem.setTitulo(dto.titulo());
        postagem.setConteudo(dto.conteudo());
        postagem.setData_publicacao(dto.data_publicacao());

        if (dto.UserId() != null) {
            userRepository.findById(dto.UserId()).ifPresent(postagem::setUser);
        }

        Postagem updated = postagemRepository.save(postagem);
        return ResponseEntity.ok(new PostagemDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if (postagemRepository.existsById(id)) {
            postagemRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // ← 204
        }
        return ResponseEntity.notFound().build();
    }
}
