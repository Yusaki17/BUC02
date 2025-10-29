package com.example.CU03.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class VehiculoDTO {
    private Long id;
    private String marca;
    private String placa;
    private String modelo;
    private Integer capacidad;
}
