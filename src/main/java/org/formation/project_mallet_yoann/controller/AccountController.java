package org.formation.project_mallet_yoann.controller;

import lombok.RequiredArgsConstructor;
import org.formation.project_mallet_yoann.dto.AccountDto;
import org.formation.project_mallet_yoann.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping("clients/{clientId}/saving-account")
    ResponseEntity<AccountDto> createSavingAccount(@PathVariable Long clientId) {
        return service.createSavingAccount(clientId).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("accounts/{id}")
    ResponseEntity<AccountDto> account(@PathVariable Long id) {
        return service.oneAccount(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("clients/{clientId}/accounts")
    ResponseEntity<List<AccountDto>> clientAccounts(@PathVariable Long clientId) {
        return service.clientAccounts(clientId).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
