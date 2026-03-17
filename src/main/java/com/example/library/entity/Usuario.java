package com.example.library.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;

    @OneToOne(cascade = CascadeType.ALL, optional = true)
    @JoinColumn(name = "numero_da_carteira", referencedColumnName = "numeroDaCarteira", nullable = true)
    @JsonManagedReference
    private CarteiraBiblioteca carteiraBiblioteca;

    @OneToMany(mappedBy = "usuario")
    @JsonManagedReference
    private List<Emprestimo> emprestimos = new ArrayList<>();

}
