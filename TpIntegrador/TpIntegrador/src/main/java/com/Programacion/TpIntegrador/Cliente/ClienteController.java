package com.Programacion.TpIntegrador.Cliente;

import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponseDto> create(@Valid @RequestBody ClienteRequestDto clienteRequestDto) {
        ClienteResponseDto nuevoCliente = clienteService.create(clienteRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listClientes() {
        List<ClienteResponseDto> clientes = clienteService.listClientes();
        return ResponseEntity.status(HttpStatus.OK).body(clientes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> updateCliente(@PathVariable Long id, @Valid @RequestBody ClienteRequestDto clienteRequestDto) {
        ClienteResponseDto clienteActualizado = clienteService.updateCliente(id, clienteRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(clienteActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        clienteService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
