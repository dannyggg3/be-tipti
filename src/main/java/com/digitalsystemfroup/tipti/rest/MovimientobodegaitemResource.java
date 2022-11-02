package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.MovimientobodegaitemDTO;
import com.digitalsystemfroup.tipti.service.MovimientobodegaitemService;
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
@RequestMapping(value = "/api/movimientobodegaitems", produces = MediaType.APPLICATION_JSON_VALUE)
public class MovimientobodegaitemResource {

    private final MovimientobodegaitemService movimientobodegaitemService;

    public MovimientobodegaitemResource(
            final MovimientobodegaitemService movimientobodegaitemService) {
        this.movimientobodegaitemService = movimientobodegaitemService;
    }

    @GetMapping
    public ResponseEntity<List<MovimientobodegaitemDTO>> getAllMovimientobodegaitems() {
        return ResponseEntity.ok(movimientobodegaitemService.findAll());
    }

    @GetMapping("/{idmovimientobodegaitem}")
    public ResponseEntity<MovimientobodegaitemDTO> getMovimientobodegaitem(
            @PathVariable final Long idmovimientobodegaitem) {
        return ResponseEntity.ok(movimientobodegaitemService.get(idmovimientobodegaitem));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createMovimientobodegaitem(
            @RequestBody @Valid final MovimientobodegaitemDTO movimientobodegaitemDTO) {
        return new ResponseEntity<>(movimientobodegaitemService.create(movimientobodegaitemDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idmovimientobodegaitem}")
    public ResponseEntity<Void> updateMovimientobodegaitem(
            @PathVariable final Long idmovimientobodegaitem,
            @RequestBody @Valid final MovimientobodegaitemDTO movimientobodegaitemDTO) {
        movimientobodegaitemService.update(idmovimientobodegaitem, movimientobodegaitemDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idmovimientobodegaitem}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteMovimientobodegaitem(
            @PathVariable final Long idmovimientobodegaitem) {
        movimientobodegaitemService.delete(idmovimientobodegaitem);
        return ResponseEntity.noContent().build();
    }

}
