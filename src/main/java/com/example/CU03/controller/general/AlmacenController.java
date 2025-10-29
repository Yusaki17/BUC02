package com.example.CU03.controller.general;

import com.example.CU03.dto.AlmacenDTO;
import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.service.service.AlmacenService;
import com.example.CU03.service.service.ConductorService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/almacen")
public class AlmacenController {
    private final AlmacenService  almacenService;

    public AlmacenController(AlmacenService almacenService) {
        this.almacenService = almacenService;
    }

    @GetMapping
    public ResponseEntity<List<AlmacenDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(almacenService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<AlmacenDTO> read(@PathVariable Long id) throws ServiceException {
        AlmacenDTO almacenDTO = almacenService.findById(id);
        return ResponseEntity.ok(almacenDTO);
    }
    @PostMapping
    public ResponseEntity<AlmacenDTO> create(@RequestBody AlmacenDTO almacenDTO) throws ServiceException {
        AlmacenDTO almacenDTO1 = almacenService.create(almacenDTO);
        return new ResponseEntity<>(almacenDTO1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<AlmacenDTO> update(@PathVariable Long id, @RequestBody AlmacenDTO almacenDTO) throws ServiceException {
        AlmacenDTO almacenDTO1 = almacenService.update(id,almacenDTO);
        return ResponseEntity.ok(almacenDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        almacenService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
