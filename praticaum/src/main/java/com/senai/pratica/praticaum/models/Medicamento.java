package com.senai.pratica.praticaum.models;

import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="medicamento")
public class Medicamento {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="lote")
    private Integer lote;

    @Column(name="data_validade")
    private LocalDate data_validade;

    @Column(name="tipo")
    private String tipo;

    @Column(name="condicao")
    private String condicao;

    @Column(name="dosagem")
    private Integer dosagem;

    public Medicamento(Integer id, Integer lote, LocalDate data_validade, String tipo, String condicao,
            Integer dosagem) {
        this.id = id;
        this.lote = lote;
        this.data_validade = data_validade;
        this.tipo = tipo;
        this.condicao = condicao;
        this.dosagem = dosagem;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public LocalDate getData_validade() {
        return data_validade;
    }

    public void setData_validade(LocalDate data_validade) {
        this.data_validade = data_validade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCondicao() {
        return condicao;
    }

    public void setCondicao(String condicao) {
        this.condicao = condicao;
    }

    public Integer getDosagem() {
        return dosagem;
    }

    public void setDosagem(Integer dosagem) {
        this.dosagem = dosagem;
    }

}
