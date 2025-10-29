package com.example.CU03.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TBL_VEHICULO")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "MARCA")
    private String marca;

    @Column(name = "PLACA")
    private String placa;

    @Column(name = "MODELO")
    private String modelo;

    @Column(name = "CAPACIDAD")
    private Integer capacidad;
}
