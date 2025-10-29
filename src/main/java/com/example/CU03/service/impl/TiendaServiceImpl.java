package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.TiendaDTO;
import com.example.CU03.entity.DetalleServicio;
import com.example.CU03.entity.Tienda;
import com.example.CU03.entity.UbicacionGPS;
import com.example.CU03.mapper.EstadoMapper;
import com.example.CU03.mapper.TiendaMapper;
import com.example.CU03.repository.EstadoRepository;
import com.example.CU03.repository.TiendaRepository;
import com.example.CU03.service.service.TiendaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TiendaServiceImpl implements TiendaService {
    private TiendaRepository tiendaRepository;
    private TiendaMapper tiendaMapper;

    public TiendaServiceImpl(TiendaMapper tiendaMapper, TiendaRepository tiendaRepository){
        this.tiendaMapper = tiendaMapper;
        this.tiendaRepository = tiendaRepository;
    }

    @Override
    public TiendaDTO create(TiendaDTO tiendaDTO) throws ServiceException {
        try {
            Tienda tienda = tiendaMapper.toEntity(tiendaDTO);
            Tienda tiendaSaved = tiendaRepository.save(tienda);
            return tiendaMapper.toDTO(tiendaSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Tiendas", e);
        }
    }

    @Override
    public TiendaDTO update(Long aLong, TiendaDTO tiendaDTO) throws ServiceException {
        try {
            Tienda tienda = tiendaRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("Tienda no encontrada"));
            tienda.setNombre(tiendaDTO.getNombre());
            tienda.setNombre(tiendaDTO.getNombre());
            tienda.setNombre(tiendaDTO.getNombre());
            UbicacionGPS ubicacionGPSUpdate = ubicacionGPSRepository.save(ubicacionGPS);
            return ubicacionGPSMapper.toDTO(ubicacionGPSUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar Tienda",e);
        }
    }

    @Override
    public TiendaDTO findById(Long aLong) throws ServiceException {
        try {
            Tienda ubicacionGPS = ubicacionGPSRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("Tienda con ID "+aLong+" no fue encontrada"));
            return ubicacionGPSMapper.toDTO(ubicacionGPS);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el Tienda con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        Tienda existente = reporteRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("Tienda no encontrado con ID: " + aLong));
        try{
            reporteRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<TiendaDTO> findAll() throws ServiceException {
        try {
            List<Tienda> ubicacionGPS = ubicacionGPSRepository.findAll();
            return ubicacionGPSMapper.toDTOs(ubicacionGPS);
        }catch (Exception e) {
            throw new ServiceException("Error al listar los Tienda",e);
        }
    }
}
