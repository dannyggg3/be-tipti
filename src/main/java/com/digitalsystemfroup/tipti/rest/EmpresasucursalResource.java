package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.EmpresasucursalDTO;
import com.digitalsystemfroup.tipti.service.EmpresasucursalService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/empresasucursals", produces = MediaType.APPLICATION_JSON_VALUE)
public class EmpresasucursalResource {

    private final EmpresasucursalService empresasucursalService;

    public EmpresasucursalResource(final EmpresasucursalService empresasucursalService) {
        this.empresasucursalService = empresasucursalService;
    }

    @GetMapping
    public ResponseEntity<List<EmpresasucursalDTO>> getAllEmpresasucursals() {
        return ResponseEntity.ok(empresasucursalService.findAll());
    }

    @GetMapping("/{idempresasucursal}")
    public ResponseEntity<EmpresasucursalDTO> getEmpresasucursal(
            @PathVariable final Long idempresasucursal) {
        return ResponseEntity.ok(empresasucursalService.get(idempresasucursal));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createEmpresasucursal(
            @RequestBody @Valid final EmpresasucursalDTO empresasucursalDTO) {
        return new ResponseEntity<>(empresasucursalService.create(empresasucursalDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idempresasucursal}")
    public ResponseEntity<Void> updateEmpresasucursal(@PathVariable final Long idempresasucursal,
            @RequestBody @Valid final EmpresasucursalDTO empresasucursalDTO) {
        empresasucursalService.update(idempresasucursal, empresasucursalDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idempresasucursal}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteEmpresasucursal(@PathVariable final Long idempresasucursal) {
        empresasucursalService.delete(idempresasucursal);
        return ResponseEntity.noContent().build();
    }

}
