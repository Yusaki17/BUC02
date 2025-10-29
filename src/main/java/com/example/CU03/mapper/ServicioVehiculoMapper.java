package com.example.CU03.mapper;

import com.example.CU03.dto.ServicioVehiculoDTO;
import com.example.CU03.entity.ServicioVehiculo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServicioVehiculoMapper extends BaseMapper<ServicioVehiculo, ServicioVehiculoDTO>{

    @Mapping(source = "conductorId.id", target = "conductorId")
    @Mapping(source = "vehiculoId.id", target = "vehiculoId")
    ServicioVehiculoDTO toDTO(ServicioVehiculo entity);

    @Mapping(source = "conductorId", target = "conductorId.id")
    @Mapping(source = "vehiculoId", target = "vehiculoId.id")
    ServicioVehiculo toEntity(ServicioVehiculoDTO dto);
}
