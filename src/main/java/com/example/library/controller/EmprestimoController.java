package com.example.library.controller;

import com.example.library.dto.request.EmprestimoRequest;
import com.example.library.dto.response.EmprestimoResponse;
import com.example.library.service.EmprestimoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping
    public ResponseEntity<EmprestimoResponse> create(@RequestBody EmprestimoRequest request) {
        EmprestimoResponse response = emprestimoService.createEmprestimo(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EmprestimoResponse>> list() {
        return ResponseEntity.ok(emprestimoService.getAllEmprestimos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprestimoResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(emprestimoService.getEmprestimoById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmprestimoResponse> update(@PathVariable Long id, @RequestBody EmprestimoRequest request) {
        return ResponseEntity.ok(emprestimoService.updateEmprestimo(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        emprestimoService.deleteEmprestimo(id);
        return ResponseEntity.noContent().build();
    }
}
