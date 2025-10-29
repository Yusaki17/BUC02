package com.example.CU03.mapper;

import com.example.CU03.dto.UbicacionGPSDTO;
import com.example.CU03.entity.UbicacionGPS;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UbicacionGPSMapper extends BaseMapper<UbicacionGPS, UbicacionGPSDTO>{
    @Mapping(source = "serviciovehiculoId.id", target = "serviciovehiculoId")
    @Mapping(source = "detalleservicioId.id", target = "detalleservicioId")
    UbicacionGPSDTO toDTO(UbicacionGPS entity);

    @Mapping(source = "serviciovehiculoId", target = "serviciovehiculoId.id")
    @Mapping(source = "detalleservicioId", target = "detalleservicioId.id")
    UbicacionGPS toEntity(UbicacionGPSDTO dto);
}
