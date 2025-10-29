package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.DetalleServicioDTO;
import com.example.CU03.entity.*;
import com.example.CU03.mapper.AlmacenMapper;
import com.example.CU03.mapper.DetalleServicioMapper;
import com.example.CU03.repository.*;
import com.example.CU03.service.service.DetalleServicioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DetalleServicioServiceImpl implements DetalleServicioService {
    private DetalleServicioRepository detalleServicioRepository;
    private DetalleServicioMapper detalleServicioMapper;
    private TiendaRepository tiendaRepository;
    private EstadoRepository estadoRepository;
    private ServicioVehiculoRepository servicioVehiculoRepository;

    public DetalleServicioServiceImpl(DetalleServicioRepository detalleServicioRepository, DetalleServicioMapper detalleServicioMapper, TiendaRepository tiendaRepository,EstadoRepository estadoRepository,ServicioVehiculoRepository servicioVehiculoRepository){
        this.detalleServicioMapper = detalleServicioMapper;
        this.detalleServicioRepository = detalleServicioRepository;
        this.tiendaRepository = tiendaRepository;
        this.estadoRepository = estadoRepository;
        this.servicioVehiculoRepository = servicioVehiculoRepository;
    }

    @Override
    public DetalleServicioDTO create(DetalleServicioDTO detalleServicioDTO) throws ServiceException {
        if(detalleServicioDTO==null){
            throw new IllegalArgumentException("El detalleServicio no puede ser nulo.");
        }
        try {
            DetalleServicio detalleServicio = detalleServicioMapper.toEntity(detalleServicioDTO);
            return detalleServicioMapper.toDTO(detalleServicioRepository.save(detalleServicio));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public DetalleServicioDTO update(Long aLong, DetalleServicioDTO detalleServicioDTO) throws ServiceException {
        if (aLong == null || detalleServicioDTO == null) {
            throw new IllegalArgumentException("El ID y el detalleServicio no pueden ser nulos");
        }
        DetalleServicio existente = detalleServicioRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("detalleServicio no encontrado con ID: " + aLong));


        try {
            existente.setObservaciones(detalleServicioDTO.getObservaciones());

            if(detalleServicioDTO.getTiendaId()!=null){
                Tienda tienda = tiendaRepository.findById(detalleServicioDTO.getTiendaId())
                        .orElseThrow(()-> new ResourceNotFoundException("Tienda no encontrado con ID "+aLong));
                existente.setTiendaId(tienda);
            }
            if(detalleServicioDTO.getEstadoId()!=null){
                Estado estado = estadoRepository.findById(detalleServicioDTO.getEstadoId())
                        .orElseThrow(()-> new ResourceNotFoundException("Estado no encontrado con ID "+aLong));
                existente.setEstadoId(estado);

            }
            if(detalleServicioDTO.getServiciovehiculoId()!=null){
                ServicioVehiculo serviciovehiculo = servicioVehiculoRepository.findById(detalleServicioDTO.getServiciovehiculoId())
                        .orElseThrow(()-> new ResourceNotFoundException("Serviciovehiculo no encontrado con ID "+aLong));
                existente.setServiciovehiculoId(serviciovehiculo);

            }

            DetalleServicio actualizado = detalleServicioRepository.save(existente);
            return detalleServicioMapper.toDTO(actualizado);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public DetalleServicioDTO findById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulos");
        }
        DetalleServicio existente = detalleServicioRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("detalleServicio no encontrado con ID: " + aLong));
        try {
            return detalleServicioMapper.toDTO(existente);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        DetalleServicio existente = detalleServicioRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("DetalleServicio no encontrado con ID: " + aLong));
        try{
            detalleServicioRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DetalleServicioDTO> findAll() throws ServiceException {
        List<DetalleServicio> detalleServicio = detalleServicioRepository.findAll();
        if (detalleServicio.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron detalleServicio ");
        }

        return detalleServicio.stream()
                .map(detalleServicioMapper::toDTO)
                .toList();
    }
}
