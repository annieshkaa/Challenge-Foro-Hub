package com.example.forohub;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
public class TopicoController {

    private final TopicoService topicoService;

    @PostMapping
    public ResponseEntity crearTopico(
            @RequestBody @Valid DatosRegistroTopico datos,
            Authentication authentication
    ) {

        String emailUsuario = authentication.getName();

        Topico topico = topicoService.crearTopico(datos, emailUsuario);

        URI uri = URI.create("/topicos/" + topico.getId());

        return ResponseEntity.created(uri).body(topico);
    }

    @GetMapping
    public ResponseEntity<List<Topico>> listarTopicos() {

        List<Topico> topicos = topicoService.listarTopicos();

        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> obtenerTopico(@PathVariable Long id) {

        Topico topico = topicoService.obtenerTopicoPorId(id);

        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarTopico datos
    ) {

        Topico topicoActualizado = topicoService.actualizarTopico(id, datos);

        return ResponseEntity.ok(topicoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}