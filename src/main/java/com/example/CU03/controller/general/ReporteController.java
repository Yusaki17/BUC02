package com.example.CU03.controller.general;
import com.example.CU03.dto.DetalleServicioDTO;
import com.example.CU03.service.service.ReporteService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/reporte")
public class ReporteController {
    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }
    @GetMapping
    public ResponseEntity<List<DetalleServicioDTO>> listAll() throws ServiceException {

        return ResponseEntity.ok(reporteService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<DetalleServicioDTO> read(@PathVariable Long id) throws ServiceException {
        DetalleServicioDTO detalleServicioDTO = reporteService.findById(id);
        return ResponseEntity.ok(detalleServicioDTO);
    }
    @PostMapping
    public ResponseEntity<DetalleServicioDTO> create(@RequestBody DetalleServicioDTO detalleServicioDTO) throws ServiceException {
        DetalleServicioDTO detalleServicioDTO1 = reporteService.create(detalleServicioDTO);
        return new ResponseEntity<>(detalleServicioDTO1,HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<DetalleServicioDTO> update(@PathVariable Long id, @RequestBody DetalleServicioDTO detalleServicioDTO) throws ServiceException {
        DetalleServicioDTO detalleServicioDTO1 = reporteService.update(id, detalleServicioDTO);
        return ResponseEntity.ok(detalleServicioDTO1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        reporteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
