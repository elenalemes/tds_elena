package br.edu.ifsul.cstsi.tds_elena.jogo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.security.access.annotation.Secured;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/jogos")
public class JogoController {

    private final JogoRepository jogoRepository;

    // Injeção das dependências da classe JogoController.
    // Em outras palavras, quais são as dependências necessárias para a classe JogoController funcionar

    public JogoController(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }


   // @GetMapping
   // public ResponseEntity<List<JogoDto>> findAll(){
    //    return ResponseEntity.ok(jogoRepository.findAll().stream());//1.criar um fluxo
    //    map.(JogoDto::new).toList();}

    @GetMapping
    public ResponseEntity<List<JogoDto>> findAll(){
        return ResponseEntity.ok(jogoRepository.findAll()
                .stream().map(JogoDto::new).toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<JogoDto> findById(@PathVariable Long id){
        Optional<Jogo> jogo = jogoRepository.findById(id);
        if(jogo.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new JogoDto(jogo.get()));
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<List<JogoDto>> findByName(@PathVariable String titulo){
        Optional<List<Jogo>> jogos = jogoRepository.findByTitulo(titulo);
        if(jogos.isEmpty() || jogos.get().isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(jogos.get().stream().map(JogoDto::new).toList());
    }

    @PostMapping
    @Secured("ROLE_ADMIN")
    public ResponseEntity<JogoDto> save(@RequestBody JogoDtoPut dto, UriComponentsBuilder uriBuilder){
        Jogo jogo = new Jogo();
        jogo.setTitulo(dto.titulo());
        jogo.setDescricao(dto.descricao());
        jogo.setJogo(dto.jogo());
        jogo.setImagem(dto.imagem());

        var p = jogoRepository.save(jogo);
        URI location = uriBuilder.path("/api/v1/jogos/{id}").buildAndExpand(p.getId()).toUri();
        return ResponseEntity.created(location).body(new JogoDto(p));
    }

    @PutMapping("/{id}")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<JogoDto> update(@PathVariable Long id, @RequestBody JogoDtoPut dto) {
        Optional<Jogo> optional = jogoRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Jogo jogo = optional.get();
        jogo.setTitulo(dto.titulo());
        jogo.setDescricao(dto.descricao());
        jogo.setJogo(dto.jogo());
        jogo.setImagem(dto.imagem());

        Jogo updated = jogoRepository.save(jogo);
        return ResponseEntity.ok(new JogoDto(updated));
    }

    @DeleteMapping("/{id}")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!jogoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        jogoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
