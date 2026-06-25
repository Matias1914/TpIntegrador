package com.Programacion.TpIntegrador.Contenedor;

import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorEmbaqueRequestDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorRequestDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contenedores")
@RequiredArgsConstructor
public class ContenedorController {

    private final ContenedorService contenedorService;

    @PostMapping
    public ResponseEntity<ContenedorResponseDto> create(@Valid @RequestBody ContenedorRequestDto requestDto) {
        ContenedorResponseDto nuevoContenedor = contenedorService.create(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoContenedor);
    }

    @GetMapping
    public ResponseEntity<List<ContenedorResponseDto>> listContenedores() {
        List<ContenedorResponseDto> contenedores = contenedorService.listContenedores();
        return ResponseEntity.status(HttpStatus.OK).body(contenedores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContenedorResponseDto> updateContenedor(@PathVariable Long id, @Valid @RequestBody ContenedorRequestDto requestDto) {
        ContenedorResponseDto contenedorActualizado = contenedorService.updateContenedor(id, requestDto);
        return ResponseEntity.status(HttpStatus.OK).body(contenedorActualizado);
    }

    @PatchMapping("/{id}/embarcar")
    public ResponseEntity<ContenedorResponseDto> embarcar(@PathVariable Long id, @Valid @RequestBody ContenedorEmbaqueRequestDto requestDto) {
        ContenedorResponseDto contenedorEmbarcado = contenedorService.embarcar(id, requestDto);
        return ResponseEntity.status(HttpStatus.OK).body(contenedorEmbarcado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contenedorService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
