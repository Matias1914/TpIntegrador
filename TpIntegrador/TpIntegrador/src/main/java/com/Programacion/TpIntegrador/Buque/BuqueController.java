package com.Programacion.TpIntegrador.Buque;

import com.Programacion.TpIntegrador.Buque.Dto.BuqueRequestDto;
import com.Programacion.TpIntegrador.Buque.Dto.BuqueResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buques")
@RequiredArgsConstructor
public class BuqueController {

    private final BuqueService buqueService;
    @PostMapping
    public ResponseEntity<BuqueResponseDto> create(@Valid @RequestBody BuqueRequestDto buqueRequestDto) {
        BuqueResponseDto nuevoBuque = buqueService.create(buqueRequestDto);
        return new ResponseEntity<>(nuevoBuque, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BuqueResponseDto>> listBuques() {
        List<BuqueResponseDto> buques = buqueService.listBuques();
        return ResponseEntity.ok(buques);
    }


    @PutMapping("/{id}")
    public ResponseEntity<BuqueResponseDto> updateBuque(@PathVariable Long id, @Valid @RequestBody BuqueRequestDto buqueRequestDto) {
        BuqueResponseDto buqueActualizado = buqueService.updateBuque(id, buqueRequestDto);
        return ResponseEntity.ok(buqueActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        buqueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

