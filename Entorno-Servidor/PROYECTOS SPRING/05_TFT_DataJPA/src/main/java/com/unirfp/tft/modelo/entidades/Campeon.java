package com.unirfp.tft.modelo.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


@EqualsAndHashCode(of = "idCampeon")
@Entity @Table(name = "CAMPEONES")
public class Campeon implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CAMPEON")
    private Integer idCampeon;

    private String nombre;
    private Integer coste;                 // int -> Integer (puede ser null)
    private Integer vida;

    @Column(name = "VELOCIDAD_ATAQUE")
    private BigDecimal velocidadAtaque;    // decimal -> BigDecimal

    @Column(name = "FECHA_ALTA")
    private LocalDate fechaAlta;           // date -> LocalDate

    // Muchos campeones -> un rasgo (unidireccional)
    @ManyToOne
    @JoinColumn(name = "ID_RASGO")         // la columna FK de CAMPEONES
    private Rasgo rasgo;                   // un OBJETO, no un int
}


