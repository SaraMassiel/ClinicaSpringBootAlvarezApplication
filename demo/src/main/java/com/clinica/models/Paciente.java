package com.clinica.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;


@Entity
@Table
public class Paciente {

    @Id
    @GeneratedValue
    private Integer id;
    private String nombre;
    private String apellido;
    private String documentoIdentidad;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefono;
    private String email;
    private Boolean activo;
    private LocalDate fechaRegistro;

    @OneToOne (mappedBy= "Paciente")
    private HistoriaClinica HistoriaClinica;

    public Paciente() {
    }

    public Paciente(Integer id, String nombre, String apellido, String documentoIdentidad, LocalDate fechaNacimiento, String direccion, String telefono, String email, Boolean activo, LocalDate fechaRegistro, HistoriaClinica historiaClinica) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documentoIdentidad = documentoIdentidad;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.activo = activo;
        this.fechaRegistro = fechaRegistro;
        HistoriaClinica = historiaClinica;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(String documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public HistoriaClinica getHistoriaClinica() {
        return HistoriaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        HistoriaClinica = historiaClinica;
    }
}
