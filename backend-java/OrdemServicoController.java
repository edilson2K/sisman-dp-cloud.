package com.defensoria.sisman.controller;

import com.defensoria.sisman.model.OrdemServico;
import com.defensoria.sisman.service.OrdemServicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Maintenance Service Orders (OS)
 * Designed for scalability in Cloud Environments (AWS/Azure)
 */
@RestController
@RequestMapping("/api/v1/maintenance-orders")
public class OrdemServicoController {

    @Autowired
    private OrdemServicoService service;

    @GetMapping
    public ResponseEntity<List<OrdemServico>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping
    public ResponseEntity<OrdemServico> create(@RequestBody OrdemServico os) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(os));
    }

    @PatchMapping("/{id}/digital-signature")
    public ResponseEntity<OrdemServico> signOrder(@PathVariable Long id, @RequestBody String signatureToken) {
        return ResponseEntity.ok(service.sign(id, signatureToken));
    }
}
