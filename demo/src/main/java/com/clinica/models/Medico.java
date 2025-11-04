package com.clinica.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;


@Entity
@Table
public class Medico {

    @Id
    @GeneratedValue
    private Integer id;

    private String nombre;
    private String apellido;
    private String especialidad;
    private String documentoIdentidad;
    private String telefono;
    private String email;
    private LocalDate fechaIngreso;
    private Boolean activo;
    private BigDecimal salario;
    private String horarioAtencion;

    @OneToOne (mappedBy= "Medico")
    private TarjetaProfesional TarjetaProfesional;

    public Medico() {
    }

    public Medico(Integer id, String nombre, String apellido, String especialidad, String documentoIdentidad, String telefono, String email, LocalDate fechaIngreso, Boolean activo, BigDecimal salario, String horarioAtencion, TarjetaProfesional tarjetaProfesional) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.documentoIdentidad = documentoIdentidad;
        this.telefono = telefono;
        this.email = email;
        this.fechaIngreso = fechaIngreso;
        this.activo = activo;
        this.salario = salario;
        this.horarioAtencion = horarioAtencion;
        TarjetaProfesional = tarjetaProfesional;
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

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(String documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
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

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    public TarjetaProfesional getTarjetaProfesional() {
        return TarjetaProfesional;
    }

    public void setTarjetaProfesional(TarjetaProfesional tarjetaProfesional) {
        TarjetaProfesional = tarjetaProfesional;
    }
}
