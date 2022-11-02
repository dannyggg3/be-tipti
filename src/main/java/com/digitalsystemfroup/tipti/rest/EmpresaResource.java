package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.EmpresaDTO;
import com.digitalsystemfroup.tipti.service.EmpresaService;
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
@RequestMapping(value = "/api/empresas", produces = MediaType.APPLICATION_JSON_VALUE)
public class EmpresaResource {

    private final EmpresaService empresaService;

    public EmpresaResource(final EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @GetMapping
    public ResponseEntity<List<EmpresaDTO>> getAllEmpresas() {
        return ResponseEntity.ok(empresaService.findAll());
    }

    @GetMapping("/{idempresa}")
    public ResponseEntity<EmpresaDTO> getEmpresa(@PathVariable final Long idempresa) {
        return ResponseEntity.ok(empresaService.get(idempresa));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createEmpresa(@RequestBody @Valid final EmpresaDTO empresaDTO) {
        return new ResponseEntity<>(empresaService.create(empresaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idempresa}")
    public ResponseEntity<Void> updateEmpresa(@PathVariable final Long idempresa,
            @RequestBody @Valid final EmpresaDTO empresaDTO) {
        empresaService.update(idempresa, empresaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idempresa}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteEmpresa(@PathVariable final Long idempresa) {
        empresaService.delete(idempresa);
        return ResponseEntity.noContent().build();
    }

}
