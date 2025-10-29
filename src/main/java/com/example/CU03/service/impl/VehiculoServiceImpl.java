package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.VehiculoDTO;
import com.example.CU03.entity.DetalleServicio;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.entity.Vehiculo;
import com.example.CU03.mapper.TiendaMapper;
import com.example.CU03.mapper.VehiculoMapper;
import com.example.CU03.repository.TiendaRepository;
import com.example.CU03.repository.VehiculoRepository;
import com.example.CU03.service.service.VehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VehiculoServiceImpl implements VehiculoService {
    private VehiculoRepository vehiculoRepository;
    private VehiculoMapper vehiculoMapper;

    public VehiculoServiceImpl(VehiculoMapper vehiculoMapper, VehiculoRepository vehiculoRepository){
        this.vehiculoMapper = vehiculoMapper;
        this.vehiculoRepository = vehiculoRepository;
    }


    @Override
    public VehiculoDTO create(VehiculoDTO vehiculoDTO) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoMapper.toEntity(vehiculoDTO);
            Vehiculo vehiculoSaved = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(vehiculoSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Vehiculo", e);
        }
    }

    @Override
    public VehiculoDTO update(Long aLong, VehiculoDTO vehiculoDTO) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("vehiculo no encontrada"));
            vehiculo.setMarca(vehiculoDTO.getMarca());
            vehiculo.setModelo(vehiculoDTO.getModelo());
            vehiculo.setPlaca(vehiculoDTO.getPlaca());
            vehiculo.setCapacidad(vehiculoDTO.getCapacidad());
            Vehiculo vehiculoUpdate = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(vehiculoUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar vehiculo",e);
        }
    }

    @Override
    public VehiculoDTO findById(Long aLong) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("vehiculo con ID "+aLong+" no fue encontrada"));
            return vehiculoMapper.toDTO(vehiculo);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el vehiculo con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        Vehiculo existente = vehiculoRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("vehiculo no encontrado con ID: " + aLong));
        try{
            vehiculoRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<VehiculoDTO> findAll() throws ServiceException {
        try {
            List<Vehiculo> vehiculo = vehiculoRepository.findAll();
            return vehiculoMapper.toDTOs(vehiculo);
        }catch (Exception e) {
            throw new ServiceException("Error al listar los vehiculo",e);
        }
    }
}