package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.UnidadmedidaDTO;
import com.digitalsystemfroup.tipti.service.UnidadmedidaService;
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
@RequestMapping(value = "/api/unidadmedidas", produces = MediaType.APPLICATION_JSON_VALUE)
public class UnidadmedidaResource {

    private final UnidadmedidaService unidadmedidaService;

    public UnidadmedidaResource(final UnidadmedidaService unidadmedidaService) {
        this.unidadmedidaService = unidadmedidaService;
    }

    @GetMapping
    public ResponseEntity<List<UnidadmedidaDTO>> getAllUnidadmedidas() {
        return ResponseEntity.ok(unidadmedidaService.findAll());
    }

    @GetMapping("/{idunidadmedida}")
    public ResponseEntity<UnidadmedidaDTO> getUnidadmedida(
            @PathVariable final Long idunidadmedida) {
        return ResponseEntity.ok(unidadmedidaService.get(idunidadmedida));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createUnidadmedida(
            @RequestBody @Valid final UnidadmedidaDTO unidadmedidaDTO) {
        return new ResponseEntity<>(unidadmedidaService.create(unidadmedidaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idunidadmedida}")
    public ResponseEntity<Void> updateUnidadmedida(@PathVariable final Long idunidadmedida,
            @RequestBody @Valid final UnidadmedidaDTO unidadmedidaDTO) {
        unidadmedidaService.update(idunidadmedida, unidadmedidaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idunidadmedida}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteUnidadmedida(@PathVariable final Long idunidadmedida) {
        unidadmedidaService.delete(idunidadmedida);
        return ResponseEntity.noContent().build();
    }

}
