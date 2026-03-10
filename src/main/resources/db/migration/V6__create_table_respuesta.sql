CREATE TABLE respuesta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    mensaje TEXT NOT NULL,
    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    solucion BOOLEAN DEFAULT FALSE,

    topico_id BIGINT NOT NULL,
    autor_id BIGINT NOT NULL,

    CONSTRAINT fk_respuesta_topico
        FOREIGN KEY (topico_id)
        REFERENCES topico(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_respuesta_autor
        FOREIGN KEY (autor_id)
        REFERENCES usuario(id)
);
