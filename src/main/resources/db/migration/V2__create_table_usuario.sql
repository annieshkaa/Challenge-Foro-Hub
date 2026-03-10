CREATE TABLE usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo_electronico VARCHAR(150) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL
);

INSERT INTO usuario (id, nombre, correo_electronico, contrasena)
VALUES (
           1,
           'Annie',
           'annie@example.com',
           '$2a$12$JkwhcfyXdI5MTq254i/n6.lJ9VYrinn6U4I81RW5jKCZcWx/iQWq.'
       );