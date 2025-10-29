package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.EstadoDTO;
import com.example.CU03.entity.DetalleServicio;
import com.example.CU03.entity.Estado;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.mapper.AlmacenMapper;
import com.example.CU03.mapper.EstadoMapper;
import com.example.CU03.repository.AlmacenRepository;
import com.example.CU03.repository.EstadoRepository;
import com.example.CU03.service.service.EstadoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EstadoServiceImpl implements EstadoService {
    private EstadoRepository estadoRepository;
    private EstadoMapper estadoMapper;

    public EstadoServiceImpl(EstadoMapper estadoMapper, EstadoRepository estadoRepository){
        this.estadoMapper = estadoMapper;
        this.estadoRepository = estadoRepository;
    }
    @Override
    public EstadoDTO create(EstadoDTO estadoDTO) throws ServiceException {
        try {
            Estado estado = estadoMapper.toEntity(estadoDTO);
            Estado estadoSaved = estadoRepository.save(estado);
            return estadoMapper.toDTO(estadoSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear estado", e);
        }

    }

    @Override
    public EstadoDTO update(Long aLong, EstadoDTO estadoDTO) throws ServiceException {
        try {
            Estado estado = estadoRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("estados no encontrados"));
            estado.setNombre(estadoDTO.getNombre());
            Estado estadoUpdate = estadoRepository.save(estado);
            return estadoMapper.toDTO(estadoUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar estado",e);
        }
    }

    @Override
    public EstadoDTO findById(Long aLong) throws ServiceException {
        try {
            Estado estado = estadoRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("estado con ID "+aLong+" no fue encontrada"));
            return estadoMapper.toDTO(estado);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el estado con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        Estado existente = estadoRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("estado no encontrado con ID: " + aLong));
        try{
            estadoRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<EstadoDTO> findAll() throws ServiceException {
        try {
            List<Estado> estado = estadoRepository.findAll();
            return estadoMapper.toDTOs(estado);
        }catch (Exception e) {
            throw new ServiceException("Error al listar los estado",e);
        }
    }
}