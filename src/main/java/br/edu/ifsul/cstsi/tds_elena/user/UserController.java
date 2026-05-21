package br.edu.ifsul.cstsi.tds_elena.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> findAll() {
        List<UserDto> users = userRepository.findAll()
                .stream()
                .map(UserDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> findById(@PathVariable Long id) {
        Optional<User> user = userRepository.findById(id);
        return user
                .map(u -> ResponseEntity.ok(new UserDto(u)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserDto> insert(@RequestBody UserDtoPut dto, UriComponentsBuilder uriBuilder) {
        User user = new User();
        user.setUsername(dto.username());
        user.setEmail(dto.email());

        User saved = userRepository.save(user);

        URI location = uriBuilder.path("/api/v1/users/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(new UserDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> update(@PathVariable Long id, @RequestBody UserDtoPut dto) {
        Optional<User> optional = userRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = optional.get();
        user.setUsername(dto.username());
        user.setEmail(dto.email());

        User updated = userRepository.save(user);
        return ResponseEntity.ok(new UserDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
