package com.senai.pratica.praticaum.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="movimentacao")
public class Movimentacao {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="registro_detalhado")
    private String registro_detalhado;

    @Column(name="entrada_medicamento")
    private LocalDate entrada_medicamento;

    @Column(name="saida_medicamento")
    private LocalDate saida_medicamento;

    @ManyToOne
    @JoinColumn(name="medicamento_id")
    private Medicamento medicamento_id;

    public Movimentacao() {
    }

    public Movimentacao(Integer id, String registro_detalhado, LocalDate entrada_medicamento,
            LocalDate saida_medicamento, Medicamento medicamento_id) {
        this.id = id;
        this.registro_detalhado = registro_detalhado;
        this.entrada_medicamento = entrada_medicamento;
        this.saida_medicamento = saida_medicamento;
        this.medicamento_id = medicamento_id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRegistro_detalhado() {
        return registro_detalhado;
    }

    public void setRegistro_detalhado(String registro_detalhado) {
        this.registro_detalhado = registro_detalhado;
    }

    public LocalDate getEntrada_medicamento() {
        return entrada_medicamento;
    }

    public void setEntrada_medicamento(LocalDate entrada_medicamento) {
        this.entrada_medicamento = entrada_medicamento;
    }

    public LocalDate getSaida_medicamento() {
        return saida_medicamento;
    }

    public void setSaida_medicamento(LocalDate saida_medicamento) {
        this.saida_medicamento = saida_medicamento;
    }

    public Medicamento getMedicamento_id() {
        return medicamento_id;
    }

    public void setMedicamento_id(Medicamento medicamento_id) {
        this.medicamento_id = medicamento_id;
    }

}
