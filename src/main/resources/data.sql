-- Perfis (papéis de acesso)
insert into perfis(id, nome) values (1, 'ROLE_ADMIN');
insert into perfis(id, nome) values (2, 'ROLE_USER');

-- Usuários (senha "123" em hash BCrypt)
insert into user(id, username, email, senha, is_confirmado)
values (1, 'Admin', 'admin@email.com', '$2a$10$HKveMsPlst41Ie2LQgpijO691lUtZ8cLfcliAO1DD9TtZxEpaEoJe', true);
insert into user(id, username, email, senha, is_confirmado)
values (2, 'Usuario', 'user@email.com', '$2a$10$HKveMsPlst41Ie2LQgpijO691lUtZ8cLfcliAO1DD9TtZxEpaEoJe', true);

-- Vínculo usuário <-> perfil
insert into user_perfis(user_id, perfis_id) values (1, 1);
insert into user_perfis(user_id, perfis_id) values (2, 2);