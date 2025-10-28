package com.clinica.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;


@Entity
@Table
public class HistoriaClinica {

    @Id
    @GeneratedValue
    private Integer id;

    private String numeroHistoria;
    private String grupoSanguineo;
    private String alergias;
    private String enfermedadesCronicas;
    private String medicamentosActuales;
    private LocalDate fechaApertura;
    private String observaciones;
    private Double peso;
    private Double altura;
    private Boolean tieneSeguro;

    @OneToOne
    @JoinColumn(name = "fk_paciente",referencedColumnName = "id")
    private Paciente Paciente;

    public HistoriaClinica() {
    }

    public HistoriaClinica(Integer id, String numeroHistoria, String grupoSanguineo, String alergias, String enfermedadesCronicas, String medicamentosActuales, LocalDate fechaApertura, String observaciones, Double peso, Double altura, Boolean tieneSeguro) {
        this.id = id;
        this.numeroHistoria = numeroHistoria;
        this.grupoSanguineo = grupoSanguineo;
        this.alergias = alergias;
        this.enfermedadesCronicas = enfermedadesCronicas;
        this.medicamentosActuales = medicamentosActuales;
        this.fechaApertura = fechaApertura;
        this.observaciones = observaciones;
        this.peso = peso;
        this.altura = altura;
        this.tieneSeguro = tieneSeguro;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroHistoria() {
        return numeroHistoria;
    }

    public void setNumeroHistoria(String numeroHistoria) {
        this.numeroHistoria = numeroHistoria;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getEnfermedadesCronicas() {
        return enfermedadesCronicas;
    }

    public void setEnfermedadesCronicas(String enfermedadesCronicas) {
        this.enfermedadesCronicas = enfermedadesCronicas;
    }

    public String getMedicamentosActuales() {
        return medicamentosActuales;
    }

    public void setMedicamentosActuales(String medicamentosActuales) {
        this.medicamentosActuales = medicamentosActuales;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Boolean getTieneSeguro() {
        return tieneSeguro;
    }

    public void setTieneSeguro(Boolean tieneSeguro) {
        this.tieneSeguro = tieneSeguro;
    }



}
