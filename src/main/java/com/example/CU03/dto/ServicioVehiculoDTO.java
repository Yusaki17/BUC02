package com.example.CU03.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServicioVehiculoDTO {
    private Long id;
    private Long conductorId;
    private Long vehiculoId;
}
