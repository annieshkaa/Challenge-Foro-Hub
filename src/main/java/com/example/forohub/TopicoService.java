package com.example.forohub;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository repository;
    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;



    public Topico crearTopico(DatosRegistroTopico datos, String emailUsuario) {

        //Optional<Usuario> autor = usuarioRepository.findByCorreoElectronico(emailUsuario);
        Usuario autor = usuarioRepository
                .findByCorreoElectronico(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow();

        Topico topico = new Topico(
                null,
                datos.titulo(),
                datos.mensaje(),
                LocalDateTime.now(),
                StatusTopico.NO_RESPONDIDO,
                autor,
                curso,
                new ArrayList<>()
        );

        return repository.save(topico);
    }

    public List<Topico> listarTopicos() {
        return repository.findAll();
    }

    public Topico obtenerTopicoPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));
    }

    public Topico actualizarTopico(Long id, DatosActualizarTopico datos) {

        Topico topico = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico not found"));

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());

        return repository.save(topico);
    }

    public void eliminarTopico(Long id) {
        Topico topico = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico not found"));
        repository.delete(topico);
    }
}