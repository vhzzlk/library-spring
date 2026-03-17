package com.example.library.service;

import com.example.library.dto.request.UsuarioRequest;
import com.example.library.dto.response.UsuarioResponse;
import com.example.library.entity.Usuario;
import com.example.library.repository.EmprestimoRepository;
import com.example.library.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmprestimoRepository emprestimoRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, EmprestimoRepository emprestimoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    @Transactional
    public UsuarioResponse createUsuario(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());

        Usuario saved = usuarioRepository.save(usuario);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> getAllUsuarios() {
        return usuarioRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UsuarioResponse getUsuarioById(Long id) {
        return usuarioRepository.findById(id).map(this::toResponse).orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));
    }

    @Transactional
    public UsuarioResponse updateUsuario(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());

        Usuario saved = usuarioRepository.save(usuario);
        return toResponse(saved);
    }

    @Transactional
    public void deleteUsuario(Long usuarioId) {
        boolean hasEmprestimos = emprestimoRepository.existsByUsuarioId(usuarioId);
        if (hasEmprestimos) {
            throw new IllegalStateException("Usuario possui emprestimos ativos e não pode ser removido.");
        }

        usuarioRepository.findById(usuarioId).ifPresent(usuarioRepository::delete);
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        UsuarioResponse r = new UsuarioResponse();
        r.setNome(usuario.getNome());
        r.setEmail(usuario.getEmail());
        if (usuario.getCarteiraBiblioteca() != null) {
            r.setNumeroDaCarteira(usuario.getCarteiraBiblioteca().getNumeroDaCarteira());
        } else {
            r.setNumeroDaCarteira(null);
        }
        return r;
    }
}
