package com.example.library.service;

import com.example.library.dto.request.CarteiraBibliotecaRequest;
import com.example.library.dto.response.CarteiraBibliotecaResponse;
import com.example.library.entity.CarteiraBiblioteca;
import com.example.library.repository.CarteiraBibliotecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarteiraBibliotecaService {

    private final CarteiraBibliotecaRepository carteiraRepository;

    public CarteiraBibliotecaService(CarteiraBibliotecaRepository carteiraRepository) {
        this.carteiraRepository = carteiraRepository;
    }

    @Transactional
    public CarteiraBibliotecaResponse createCarteira(CarteiraBibliotecaRequest request) {
        CarteiraBiblioteca carteira = new CarteiraBiblioteca();
        carteira.setDataEmissao(request.getDataEmissao());
        carteira.setValido(request.isValido());

        CarteiraBiblioteca saved = carteiraRepository.save(carteira);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<CarteiraBibliotecaResponse> getAllCarteiras() {
        return carteiraRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CarteiraBibliotecaResponse getCarteiraById(Long numeroDaCarteira) {
        return carteiraRepository.findById(numeroDaCarteira).map(this::toResponse).orElseThrow(() -> new IllegalArgumentException("Carteira não encontrada"));
    }

    @Transactional
    public CarteiraBibliotecaResponse updateCarteira(Long numeroDaCarteira, CarteiraBibliotecaRequest request) {
        CarteiraBiblioteca carteira = carteiraRepository.findById(numeroDaCarteira).orElseThrow(() -> new IllegalArgumentException("Carteira não encontrada"));
        carteira.setDataEmissao(request.getDataEmissao());
        carteira.setValido(request.isValido());

        CarteiraBiblioteca saved = carteiraRepository.save(carteira);
        return toResponse(saved);
    }

    @Transactional
    public void deleteCarteira(Long numeroDaCarteira) {
        carteiraRepository.findById(numeroDaCarteira).ifPresent(carteiraRepository::delete);
    }

    private CarteiraBibliotecaResponse toResponse(CarteiraBiblioteca carteira) {
        CarteiraBibliotecaResponse r = new CarteiraBibliotecaResponse();
        r.setNumeroDaCarteira(carteira.getNumeroDaCarteira());
        r.setDataEmissao(carteira.getDataEmissao());
        r.setValido(carteira.isValido());
        return r;
    }
}
