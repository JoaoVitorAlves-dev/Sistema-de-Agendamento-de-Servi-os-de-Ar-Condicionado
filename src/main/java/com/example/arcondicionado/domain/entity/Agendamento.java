package com.example.arcondicionado.domain.entity;

import com.example.arcondicionado.domain.enums.StatusAgendamento;
import jakarta.persistence.*;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "tb_agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tecnico_id")
    private Tecnico tecnico;

    @Setter
    @Column(nullable = false)
    private LocalDate data;

    @Setter
    @Column(nullable = false)
    private LocalTime horario;

    @Setter
    @Column(nullable = false)
    private String endereco;

    @Setter
    @Column(nullable = false)
    private String observacao;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAgendamento status = StatusAgendamento.PENDENTE;

    public Agendamento() {
    }

    public Agendamento(Long id, Cliente cliente, Tecnico tecnico, LocalDate data, LocalTime horario, String endereco, String observacao, StatusAgendamento status) {
        this.id = id;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.data = data;
        this.horario = horario;
        this.endereco = endereco;
        this.observacao = observacao;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getObservacao() {
        return observacao;
    }

    public StatusAgendamento getStatus() {
        return status;
    }
}
