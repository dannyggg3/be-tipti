package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.SistemaDTO;
import com.digitalsystemfroup.tipti.service.SistemaService;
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
@RequestMapping(value = "/api/sistemas", produces = MediaType.APPLICATION_JSON_VALUE)
public class SistemaResource {

    private final SistemaService sistemaService;

    public SistemaResource(final SistemaService sistemaService) {
        this.sistemaService = sistemaService;
    }

    @GetMapping
    public ResponseEntity<List<SistemaDTO>> getAllSistemas() {
        return ResponseEntity.ok(sistemaService.findAll());
    }

    @GetMapping("/{idsistema}")
    public ResponseEntity<SistemaDTO> getSistema(@PathVariable final Long idsistema) {
        return ResponseEntity.ok(sistemaService.get(idsistema));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createSistema(@RequestBody @Valid final SistemaDTO sistemaDTO) {
        return new ResponseEntity<>(sistemaService.create(sistemaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idsistema}")
    public ResponseEntity<Void> updateSistema(@PathVariable final Long idsistema,
            @RequestBody @Valid final SistemaDTO sistemaDTO) {
        sistemaService.update(idsistema, sistemaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idsistema}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteSistema(@PathVariable final Long idsistema) {
        sistemaService.delete(idsistema);
        return ResponseEntity.noContent().build();
    }

}
