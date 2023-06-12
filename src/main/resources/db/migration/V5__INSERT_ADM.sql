-- Senha: Adm#HealthMonitor.
insert into users (usr_id, usr_email, usr_ativo, usr_name, usr_password, usr_surname, usr_type)
    values((select max(u.usr_id)+1 from users u), 'admDefault@email.com', true, 'Administrador', '$2a$10$KxcCq9Vzn7.ljfbN3TlQyOO1d4muQhJkHK6xGxyp3C7rBl4IbBgpe', 'Clínica', 'ADMINISTRATOR');

insert into administrators (adm_usr_id)
    values((select u.usr_id from users u where u.usr_email = 'admDefault@email.com'));
