package com.example.library.service;

import com.example.library.dto.request.EmprestimoRequest;
import com.example.library.dto.response.EmprestimoResponse;
import com.example.library.entity.Emprestimo;
import com.example.library.entity.Usuario;
import com.example.library.repository.EmprestimoRepository;
import com.example.library.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository, UsuarioRepository usuarioRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public EmprestimoResponse createEmprestimo(EmprestimoRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId()).orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setDataEmprestimo(request.getDataEmprestimo());
        emprestimo.setDataDevolucao(request.getDataDevolucao());
        emprestimo.setUsuario(usuario);

        // sincronizar ambos os lados da relação
        usuario.getEmprestimos().add(emprestimo);

        Emprestimo saved = emprestimoRepository.save(emprestimo);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<EmprestimoResponse> getAllEmprestimos() {
        return emprestimoRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EmprestimoResponse getEmprestimoById(Long id) {
        return emprestimoRepository.findById(id).map(this::toResponse).orElseThrow(() -> new IllegalArgumentException("Emprestimo não encontrado"));
    }

    @Transactional
    public EmprestimoResponse updateEmprestimo(Long id, EmprestimoRequest request) {
        Emprestimo emprestimo = emprestimoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Emprestimo não encontrado"));
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId()).orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));

        emprestimo.setDataEmprestimo(request.getDataEmprestimo());
        emprestimo.setDataDevolucao(request.getDataDevolucao());
        emprestimo.setUsuario(usuario);

        Emprestimo saved = emprestimoRepository.save(emprestimo);
        return toResponse(saved);
    }

    @Transactional
    public void deleteEmprestimo(Long id) {
        // O @PreRemove em Emprestimo vai lançar exceção, então nunca vai chegar aqui
        emprestimoRepository.findById(id).ifPresent(emprestimoRepository::delete);
    }

    private EmprestimoResponse toResponse(Emprestimo emprestimo) {
        EmprestimoResponse r = new EmprestimoResponse();
        r.setId(emprestimo.getId());
        r.setDataEmprestimo(emprestimo.getDataEmprestimo());
        r.setDataDevolucao(emprestimo.getDataDevolucao());
        if (emprestimo.getUsuario() != null) {
            r.setUsuarioId(emprestimo.getUsuario().getId());
        }
        return r;
    }
}
