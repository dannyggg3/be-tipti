package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.AuditoriaentidadDTO;
import com.digitalsystemfroup.tipti.service.AuditoriaentidadService;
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
@RequestMapping(value = "/api/auditoriaentidads", produces = MediaType.APPLICATION_JSON_VALUE)
public class AuditoriaentidadResource {

    private final AuditoriaentidadService auditoriaentidadService;

    public AuditoriaentidadResource(final AuditoriaentidadService auditoriaentidadService) {
        this.auditoriaentidadService = auditoriaentidadService;
    }

    @GetMapping
    public ResponseEntity<List<AuditoriaentidadDTO>> getAllAuditoriaentidads() {
        return ResponseEntity.ok(auditoriaentidadService.findAll());
    }

    @GetMapping("/{idauditoriaentidad}")
    public ResponseEntity<AuditoriaentidadDTO> getAuditoriaentidad(
            @PathVariable final Long idauditoriaentidad) {
        return ResponseEntity.ok(auditoriaentidadService.get(idauditoriaentidad));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createAuditoriaentidad(
            @RequestBody @Valid final AuditoriaentidadDTO auditoriaentidadDTO) {
        return new ResponseEntity<>(auditoriaentidadService.create(auditoriaentidadDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idauditoriaentidad}")
    public ResponseEntity<Void> updateAuditoriaentidad(@PathVariable final Long idauditoriaentidad,
            @RequestBody @Valid final AuditoriaentidadDTO auditoriaentidadDTO) {
        auditoriaentidadService.update(idauditoriaentidad, auditoriaentidadDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idauditoriaentidad}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteAuditoriaentidad(
            @PathVariable final Long idauditoriaentidad) {
        auditoriaentidadService.delete(idauditoriaentidad);
        return ResponseEntity.noContent().build();
    }

}
