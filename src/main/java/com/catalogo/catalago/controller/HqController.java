package com.catalogo.catalago.controller;

import com.catalogo.catalago.entity.Hq;
import com.catalogo.catalago.service.HqService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hqs")
public class HqController {

    private final HqService hqService;

    public HqController(HqService hqService) {
        this.hqService = hqService;
    }

    @PostMapping
    public ResponseEntity<Hq> cadastrar(@Valid @RequestBody Hq hq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hqService.cadastrar(hq));
    }

    @GetMapping
    public ResponseEntity<List<Hq>> listarTodas() {
        return ResponseEntity.ok(hqService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hq> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(hqService.buscarPorId(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Hq> atualizarCompleto(@PathVariable Long id, @Valid @RequestBody Hq hq) {
        return ResponseEntity.ok(hqService.atualizarCompleto(id, hq));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Hq> atualizarParcial(@PathVariable Long id, @RequestBody Hq hq) {
        return ResponseEntity.ok(hqService.atualizarParcial(id, hq));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        hqService.deletar(id);
        return ResponseEntity.noContent().build();
    }



}