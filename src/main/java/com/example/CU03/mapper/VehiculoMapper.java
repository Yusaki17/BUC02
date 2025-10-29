package com.example.CU03.mapper;

import com.example.CU03.dto.VehiculoDTO;
import com.example.CU03.entity.Vehiculo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VehiculoMapper extends BaseMapper<Vehiculo, VehiculoDTO>{
}
