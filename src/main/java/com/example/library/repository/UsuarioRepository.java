package com.example.library.repository;

import com.example.library.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCarteiraBibliotecaNumeroDaCarteira(Long numeroDaCarteira);
}
