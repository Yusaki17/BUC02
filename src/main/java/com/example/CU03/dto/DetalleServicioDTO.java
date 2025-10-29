package com.example.CU03.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DetalleServicioDTO {
    private Long id;
    private String observaciones;
    private Long tiendaId;
    private Long EstadoId;
    private Long serviciovehiculoId;

}
