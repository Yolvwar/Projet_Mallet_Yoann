package org.formation.project_mallet_yoann.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.project_mallet_yoann.dto.ClientCreateDto;
import org.formation.project_mallet_yoann.dto.ClientDto;
import org.formation.project_mallet_yoann.dto.ClientUpdateDto;
import org.formation.project_mallet_yoann.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;

    @PostMapping
    ClientDto create(@RequestBody @Valid ClientCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping
    List<ClientDto> clients() {
        return service.allClients();
    }

    @GetMapping("{id}")
    ResponseEntity<ClientDto> client(@PathVariable Long id) {
        return service.oneClient(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    ResponseEntity<ClientDto> update(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
        return service.update(id, dto).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
