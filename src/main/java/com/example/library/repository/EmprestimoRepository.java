package com.example.library.repository;

import com.example.library.entity.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    boolean existsByUsuarioId(Long usuarioId);
}
