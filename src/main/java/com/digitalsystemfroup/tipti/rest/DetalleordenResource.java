package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.DetalleordenDTO;
import com.digitalsystemfroup.tipti.service.DetalleordenService;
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
@RequestMapping(value = "/api/detalleordens", produces = MediaType.APPLICATION_JSON_VALUE)
public class DetalleordenResource {

    private final DetalleordenService detalleordenService;

    public DetalleordenResource(final DetalleordenService detalleordenService) {
        this.detalleordenService = detalleordenService;
    }

    @GetMapping
    public ResponseEntity<List<DetalleordenDTO>> getAllDetalleordens() {
        return ResponseEntity.ok(detalleordenService.findAll());
    }

    @GetMapping("/{iddetalleorden}")
    public ResponseEntity<DetalleordenDTO> getDetalleorden(
            @PathVariable final Long iddetalleorden) {
        return ResponseEntity.ok(detalleordenService.get(iddetalleorden));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createDetalleorden(
            @RequestBody @Valid final DetalleordenDTO detalleordenDTO) {
        return new ResponseEntity<>(detalleordenService.create(detalleordenDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{iddetalleorden}")
    public ResponseEntity<Void> updateDetalleorden(@PathVariable final Long iddetalleorden,
            @RequestBody @Valid final DetalleordenDTO detalleordenDTO) {
        detalleordenService.update(iddetalleorden, detalleordenDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{iddetalleorden}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteDetalleorden(@PathVariable final Long iddetalleorden) {
        detalleordenService.delete(iddetalleorden);
        return ResponseEntity.noContent().build();
    }

}
