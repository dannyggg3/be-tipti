package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.DetalleprecioDTO;
import com.digitalsystemfroup.tipti.service.DetalleprecioService;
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
@RequestMapping(value = "/api/detalleprecios", produces = MediaType.APPLICATION_JSON_VALUE)
public class DetalleprecioResource {

    private final DetalleprecioService detalleprecioService;

    public DetalleprecioResource(final DetalleprecioService detalleprecioService) {
        this.detalleprecioService = detalleprecioService;
    }

    @GetMapping
    public ResponseEntity<List<DetalleprecioDTO>> getAllDetalleprecios() {
        return ResponseEntity.ok(detalleprecioService.findAll());
    }

    @GetMapping("/{iddetalleprecio}")
    public ResponseEntity<DetalleprecioDTO> getDetalleprecio(
            @PathVariable final Long iddetalleprecio) {
        return ResponseEntity.ok(detalleprecioService.get(iddetalleprecio));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createDetalleprecio(
            @RequestBody @Valid final DetalleprecioDTO detalleprecioDTO) {
        return new ResponseEntity<>(detalleprecioService.create(detalleprecioDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{iddetalleprecio}")
    public ResponseEntity<Void> updateDetalleprecio(@PathVariable final Long iddetalleprecio,
            @RequestBody @Valid final DetalleprecioDTO detalleprecioDTO) {
        detalleprecioService.update(iddetalleprecio, detalleprecioDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{iddetalleprecio}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteDetalleprecio(@PathVariable final Long iddetalleprecio) {
        detalleprecioService.delete(iddetalleprecio);
        return ResponseEntity.noContent().build();
    }

}
