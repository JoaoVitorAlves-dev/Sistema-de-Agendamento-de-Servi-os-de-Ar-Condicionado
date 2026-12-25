package com.example.arcondicionado.domain.entity;

import com.example.arcondicionado.domain.enums.Role;
import jakarta.persistence.*;
import lombok.Setter;

@Entity
@Table(name = "tb_cliente")
public class Cliente {

    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Setter
    @Column(nullable = false, unique = true)
    private String telefone;

    @Setter
    @Column(nullable = false, unique = true)
    private String cpf;

    @Setter
    @Column(nullable = false, unique = true)
    private String email;

    @Setter
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private final Role role = Role.CLIENTE;

    public Cliente() {
    }

    public Cliente(Long id, String nome, String telefone, String cpf, String email, String password) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
        this.email = email;
        this.password = password;
    }


    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }
}
