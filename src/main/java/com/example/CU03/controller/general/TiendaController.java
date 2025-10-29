package com.example.CU03.controller.general;

import com.example.CU03.dto.ConductorDTO;
import com.example.CU03.dto.TiendaDTO;
import com.example.CU03.service.service.ConductorService;
import com.example.CU03.service.service.TiendaService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/tienda")
public class TiendaController {
    private final TiendaService tiendaService;

    public TiendaController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }
    @GetMapping
    public ResponseEntity<List<TiendaDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(tiendaService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<TiendaDTO> read(@PathVariable Long id) throws ServiceException {
        TiendaDTO tiendaDTO = tiendaService.findById(id);
        return ResponseEntity.ok(tiendaDTO);
    }
    @PostMapping
    public ResponseEntity<TiendaDTO> create(@RequestBody TiendaDTO tiendaDTO) throws ServiceException {
        TiendaDTO tiendaDTO1 = tiendaService.create(tiendaDTO);
        return new ResponseEntity<>(tiendaDTO1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<TiendaDTO> update(@PathVariable Long id, @RequestBody TiendaDTO tiendaDTO) throws ServiceException {
        TiendaDTO tiendaDTO1 = tiendaService.update(id,tiendaDTO);
        return ResponseEntity.ok(tiendaDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        tiendaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

