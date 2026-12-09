package com.presgo.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Entity
@Table(name = "estancias")
public class Estancia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "obra_id", nullable = false)
    private Obra obra;

    @NotBlank
    @Column(nullable = false)
    private String nombre;

    private String planta;

    private BigDecimal largo;
    private BigDecimal ancho;
    private BigDecimal alto;

    @Column(name = "superficie_util")
    private BigDecimal superficieUtil;

    @Column(name = "perimetro_bruto")
    private BigDecimal perimetroBruto;

    @Column(name = "paredes_netas")
    private BigDecimal paredesNetas;

    public Estancia() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPlanta() {
        return planta;
    }

    public void setPlanta(String planta) {
        this.planta = planta;
    }

    public BigDecimal getLargo() {
        return largo;
    }

    public void setLargo(BigDecimal largo) {
        this.largo = largo;
    }

    public BigDecimal getAncho() {
        return ancho;
    }

    public void setAncho(BigDecimal ancho) {
        this.ancho = ancho;
    }

    public BigDecimal getAlto() {
        return alto;
    }

    public void setAlto(BigDecimal alto) {
        this.alto = alto;
    }

    public BigDecimal getSuperficieUtil() {
        return superficieUtil;
    }

    public void setSuperficieUtil(BigDecimal superficieUtil) {
        this.superficieUtil = superficieUtil;
    }

    public BigDecimal getPerimetroBruto() {
        return perimetroBruto;
    }

    public void setPerimetroBruto(BigDecimal perimetroBruto) {
        this.perimetroBruto = perimetroBruto;
    }

    public BigDecimal getParedesNetas() {
        return paredesNetas;
    }

    public void setParedesNetas(BigDecimal paredesNetas) {
        this.paredesNetas = paredesNetas;
    }
}
