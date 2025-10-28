package com.clinica.models;

import jakarta.persistence.*;


@Entity
@Table
public class TarjetaProfesional {

    @Id
    @GeneratedValue
    private Integer id;
    private String nombreCompleto;
    private String universidad;
    private String profesion;
    private Integer idNumber;
    private String fechaGrado;
    private String fechaVencimiento;
    private String foto;
    private String ciudad;
    private String especialidad;


    @OneToOne
    @JoinColumn(name = "fk_medico",referencedColumnName = "id")
    private Medico Medico;

    public TarjetaProfesional() {
    }

    public TarjetaProfesional(Integer id, String nombreCompleto, String universidad, String profesion, Integer idNumber, String fechaGrado, String fechaVencimiento, String foto, String ciudad, String especialidad, Medico medico) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.universidad = universidad;
        this.profesion = profesion;
        this.idNumber = idNumber;
        this.fechaGrado = fechaGrado;
        this.fechaVencimiento = fechaVencimiento;
        this.foto = foto;
        this.ciudad = ciudad;
        this.especialidad = especialidad;
        Medico = medico;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public Integer getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(Integer idNumber) {
        this.idNumber = idNumber;
    }

    public String getFechaGrado() {
        return fechaGrado;
    }

    public void setFechaGrado(String fechaGrado) {
        this.fechaGrado = fechaGrado;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Medico getMedico() {
        return Medico;
    }

    public void setMedico(Medico medico) {
        Medico = medico;
    }
}
