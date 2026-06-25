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
        return new ResponseEntity<>(nuevoContenedor, HttpStatus.CREATED);
    }

    // 2. Consulta General Filtro activo = true (GET)
    @GetMapping
    public ResponseEntity<List<ContenedorResponseDto>> listContenedores() {
        List<ContenedorResponseDto> contenedores = contenedorService.listContenedores();
        return ResponseEntity.ok(contenedores);
    }

    // 3. Modificación del Contenedor (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<ContenedorResponseDto> updateContenedor(
            @PathVariable Long id,
            @Valid @RequestBody ContenedorRequestDto requestDto) {
        ContenedorResponseDto contenedorActualizado = contenedorService.updateContenedor(id, requestDto);
        return ResponseEntity.ok(contenedorActualizado);
    }

    // 4. Operación Especial de Embarque (PATCH)
    @PatchMapping("/{id}/embarcar")
    public ResponseEntity<ContenedorResponseDto> embarcar(
            @PathVariable Long id,
            @Valid @RequestBody ContenedorEmbaqueRequestDto requestDto) {
        ContenedorResponseDto contenedorEmbarcado = contenedorService.embarcar(id, requestDto);
        return ResponseEntity.ok(contenedorEmbarcado);
    }

    // 5. Baja Lógica (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contenedorService.delete(id);
        return ResponseEntity.noContent().build(); // Retorna un estado 244 No Content que es estándar para DELETE exitosos
    }
}
