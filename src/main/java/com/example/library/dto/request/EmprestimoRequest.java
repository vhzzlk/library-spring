package com.example.library.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmprestimoRequest {
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private Long usuarioId;
}
