package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.AuditoriacampoentidadDTO;
import com.digitalsystemfroup.tipti.service.AuditoriacampoentidadService;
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
@RequestMapping(value = "/api/auditoriacampoentidads", produces = MediaType.APPLICATION_JSON_VALUE)
public class AuditoriacampoentidadResource {

    private final AuditoriacampoentidadService auditoriacampoentidadService;

    public AuditoriacampoentidadResource(
            final AuditoriacampoentidadService auditoriacampoentidadService) {
        this.auditoriacampoentidadService = auditoriacampoentidadService;
    }

    @GetMapping
    public ResponseEntity<List<AuditoriacampoentidadDTO>> getAllAuditoriacampoentidads() {
        return ResponseEntity.ok(auditoriacampoentidadService.findAll());
    }

    @GetMapping("/{idauditoriacampoentidad}")
    public ResponseEntity<AuditoriacampoentidadDTO> getAuditoriacampoentidad(
            @PathVariable final Long idauditoriacampoentidad) {
        return ResponseEntity.ok(auditoriacampoentidadService.get(idauditoriacampoentidad));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createAuditoriacampoentidad(
            @RequestBody @Valid final AuditoriacampoentidadDTO auditoriacampoentidadDTO) {
        return new ResponseEntity<>(auditoriacampoentidadService.create(auditoriacampoentidadDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idauditoriacampoentidad}")
    public ResponseEntity<Void> updateAuditoriacampoentidad(
            @PathVariable final Long idauditoriacampoentidad,
            @RequestBody @Valid final AuditoriacampoentidadDTO auditoriacampoentidadDTO) {
        auditoriacampoentidadService.update(idauditoriacampoentidad, auditoriacampoentidadDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idauditoriacampoentidad}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteAuditoriacampoentidad(
            @PathVariable final Long idauditoriacampoentidad) {
        auditoriacampoentidadService.delete(idauditoriacampoentidad);
        return ResponseEntity.noContent().build();
    }

}
