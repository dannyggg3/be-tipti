package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.ProvinciaDTO;
import com.digitalsystemfroup.tipti.service.ProvinciaService;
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
@RequestMapping(value = "/api/provincias", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProvinciaResource {

    private final ProvinciaService provinciaService;

    public ProvinciaResource(final ProvinciaService provinciaService) {
        this.provinciaService = provinciaService;
    }

    @GetMapping
    public ResponseEntity<List<ProvinciaDTO>> getAllProvincias() {
        return ResponseEntity.ok(provinciaService.findAll());
    }

    @GetMapping("/{idprovincia}")
    public ResponseEntity<ProvinciaDTO> getProvincia(@PathVariable final Long idprovincia) {
        return ResponseEntity.ok(provinciaService.get(idprovincia));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createProvincia(
            @RequestBody @Valid final ProvinciaDTO provinciaDTO) {
        return new ResponseEntity<>(provinciaService.create(provinciaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idprovincia}")
    public ResponseEntity<Void> updateProvincia(@PathVariable final Long idprovincia,
            @RequestBody @Valid final ProvinciaDTO provinciaDTO) {
        provinciaService.update(idprovincia, provinciaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idprovincia}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteProvincia(@PathVariable final Long idprovincia) {
        provinciaService.delete(idprovincia);
        return ResponseEntity.noContent().build();
    }

}
