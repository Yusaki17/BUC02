package com.example.CU03.service.impl;

import com.example.CU03.controller.exceptions.ResourceNotFoundException;
import com.example.CU03.dto.AlmacenDTO;
import com.example.CU03.entity.Almacen;
import com.example.CU03.mapper.AlmacenMapper;
import com.example.CU03.repository.AlmacenRepository;
import com.example.CU03.service.service.AlmacenService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AlmacenServiceImpl implements AlmacenService {
    private AlmacenRepository almacenRepository;
    private AlmacenMapper almacenMapper;

    public AlmacenServiceImpl(AlmacenMapper almacenMapper, AlmacenRepository almacenRepository){
        this.almacenMapper = almacenMapper;
        this.almacenRepository = almacenRepository;
    }
    
    @Override
    public AlmacenDTO create(AlmacenDTO almacenDTO) throws ServiceException {
        try {
            Almacen almacen = almacenMapper.toEntity(almacenDTO);
            Almacen almacenSaved = almacenRepository.save(almacen);
            return almacenMapper.toDTO(almacenSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear almacen", e);
        }
    }
    @Override
    public AlmacenDTO update(Long aLong, AlmacenDTO almacenDTO) throws ServiceException {
        try {
            Almacen almacen = almacenRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("almacen no encontrado"));
            almacen.setNombre(almacenDTO.getNombre());
            Almacen almacenUpdate = almacenRepository.save(almacen);
            return almacenMapper.toDTO(almacenUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar almacen",e);
        }
    }

    @Override
    public AlmacenDTO findById(Long aLong) throws ServiceException {
        try {
            Almacen almacen = almacenRepository.findById(aLong).orElseThrow(() -> new ResourceNotFoundException("almacen con ID "+aLong+" no fue encontrada"));
            return almacenMapper.toDTO(almacen);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el almacen con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        Almacen existente = almacenRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("almacen no encontrado con ID: " + aLong));
        try{
            almacenRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<AlmacenDTO> findAll() throws ServiceException {
        try {
            List<Almacen> almacen = almacenRepository.findAll();
            return almacenMapper.toDTOs(almacen);
        }catch (Exception e) {
            throw new ServiceException("Error al listar los almacenes",e);
        }
    }
}