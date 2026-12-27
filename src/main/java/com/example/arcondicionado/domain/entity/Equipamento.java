package com.example.arcondicionado.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_equipamentos")
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private String modelo;

    @Column(nullable = false)
    private Integer btus;

    @Column(nullable = false)
    private String tipo;


    public Equipamento() {
    }

    public Equipamento(Long id, String marca, String modelo, Integer btus, String tipo) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.btus = btus;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getBtus() {
        return btus;
    }

    public void setBtus(Integer btus) {
        this.btus = btus;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
