package com.example.library.controller;

import com.example.library.dto.request.CarteiraBibliotecaRequest;
import com.example.library.dto.response.CarteiraBibliotecaResponse;
import com.example.library.service.CarteiraBibliotecaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carteiras")
public class CarteiraBibliotecaController {

    private final CarteiraBibliotecaService carteiraService;

    public CarteiraBibliotecaController(CarteiraBibliotecaService carteiraService) {
        this.carteiraService = carteiraService;
    }

    @PostMapping
    public ResponseEntity<CarteiraBibliotecaResponse> create(@RequestBody CarteiraBibliotecaRequest request) {
        CarteiraBibliotecaResponse response = carteiraService.createCarteira(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CarteiraBibliotecaResponse>> list() {
        return ResponseEntity.ok(carteiraService.getAllCarteiras());
    }

    @GetMapping("/{numeroDaCarteira}")
    public ResponseEntity<CarteiraBibliotecaResponse> getById(@PathVariable Long numeroDaCarteira) {
        return ResponseEntity.ok(carteiraService.getCarteiraById(numeroDaCarteira));
    }

    @PutMapping("/{numeroDaCarteira}")
    public ResponseEntity<CarteiraBibliotecaResponse> update(@PathVariable Long numeroDaCarteira, @RequestBody CarteiraBibliotecaRequest request) {
        return ResponseEntity.ok(carteiraService.updateCarteira(numeroDaCarteira, request));
    }

    @DeleteMapping("/{numeroDaCarteira}")
    public ResponseEntity<Void> delete(@PathVariable Long numeroDaCarteira) {
        carteiraService.deleteCarteira(numeroDaCarteira);
        return ResponseEntity.noContent().build();
    }
}
