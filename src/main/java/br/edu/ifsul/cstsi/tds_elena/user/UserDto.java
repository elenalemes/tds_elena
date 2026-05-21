package br.edu.ifsul.cstsi.tds_elena.user;

import java.io.Serializable;

/**
 * DTO for {@link User}
 */
public record UserDto(Long id, String username, String email) implements Serializable {

    public UserDto(User user) {
        this(user.getId(), user.getUsername(), user.getEmail());
    }
}
