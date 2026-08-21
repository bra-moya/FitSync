package com.gimnasio.gestion_gimnasio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "membresias")
public class Membresia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_membresia")
    private Long idMembresia;

    @NotBlank(message = "{membresia.nombre.requerido}")
    @Column(name = "nombre_membresia", nullable = false, length = 50)
    private String nombreMembresia;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @NotNull(message = "{membresia.precio.requerido}")
    @Positive(message = "{membresia.precio.positivo}")
    @Column(name = "precio", nullable = false)
    private Double precio;

    @NotNull(message = "{membresia.duracion.requerida}")
    @Positive(message = "{membresia.duracion.positiva}")
    @Column(name = "duracion_dias", nullable = false)
    private Integer duracionDias;

    public Membresia() {
    }

    public Membresia(String nombreMembresia, String descripcion, Double precio, Integer duracionDias) {
        this.nombreMembresia = nombreMembresia;
        this.descripcion = descripcion;
        this.precio = precio;
        this.duracionDias = duracionDias;
    }

    public Long getIdMembresia() {
        return idMembresia;
    }

    public void setIdMembresia(Long idMembresia) {
        this.idMembresia = idMembresia;
    }

    public String getNombreMembresia() {
        return nombreMembresia;
    }

    public void setNombreMembresia(String nombreMembresia) {
        this.nombreMembresia = nombreMembresia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(Integer duracionDias) {
        this.duracionDias = duracionDias;
    }
}
