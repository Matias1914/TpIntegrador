package com.Programacion.TpIntegrador.Puerto;

import com.Programacion.TpIntegrador.Puerto.Dto.PuertoRequestDto;
import com.Programacion.TpIntegrador.Puerto.Dto.PuertoResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/puertos")
@RequiredArgsConstructor

public class PuertoController {

    private final PuertoService puertoService;

    @PostMapping
    public ResponseEntity<PuertoResponseDto> create(@Valid @RequestBody PuertoRequestDto puertoRequestDto) {
        PuertoResponseDto nuevoPuerto = puertoService.create(puertoRequestDto);
        return new ResponseEntity<>(nuevoPuerto, HttpStatus.CREATED); // HTTP 201 Created
    }

    @GetMapping
    public ResponseEntity<List<PuertoResponseDto>> listPuertos() {
        List<PuertoResponseDto> puertos = puertoService.listPuertos();
        return ResponseEntity.ok(puertos); // HTTP 200 OK
    }

    @PutMapping("/{id}")
    public ResponseEntity<PuertoResponseDto> updatePuerto(
            @PathVariable Long id,
            @Valid @RequestBody PuertoRequestDto puertoRequestDto) {
        PuertoResponseDto puertoActualizado = puertoService.updatePuerto(id, puertoRequestDto);
        return ResponseEntity.ok(puertoActualizado); // HTTP 200 OK
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        puertoService.delete(id);
        return ResponseEntity.noContent().build(); // HTTP 204 No Content (ideal para bajas lógicas/físicas exitosas)
    }

}
