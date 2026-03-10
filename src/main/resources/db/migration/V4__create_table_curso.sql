CREATE TABLE curso (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    categoria VARCHAR(100) NOT NULL
);

INSERT INTO curso (id, nombre, categoria)
VALUES (
           1,
           'Java 101',
           'JAVA'
       );