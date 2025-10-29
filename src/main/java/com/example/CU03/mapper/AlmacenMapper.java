package com.example.CU03.mapper;

import com.example.CU03.dto.AlmacenDTO;
import com.example.CU03.entity.Almacen;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlmacenMapper extends BaseMapper<Almacen, AlmacenDTO>{
}
