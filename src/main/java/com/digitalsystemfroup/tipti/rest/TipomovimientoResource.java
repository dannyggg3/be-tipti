package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.TipomovimientoDTO;
import com.digitalsystemfroup.tipti.service.TipomovimientoService;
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
@RequestMapping(value = "/api/tipomovimientos", produces = MediaType.APPLICATION_JSON_VALUE)
public class TipomovimientoResource {

    private final TipomovimientoService tipomovimientoService;

    public TipomovimientoResource(final TipomovimientoService tipomovimientoService) {
        this.tipomovimientoService = tipomovimientoService;
    }

    @GetMapping
    public ResponseEntity<List<TipomovimientoDTO>> getAllTipomovimientos() {
        return ResponseEntity.ok(tipomovimientoService.findAll());
    }

    @GetMapping("/{idtipomovimiento}")
    public ResponseEntity<TipomovimientoDTO> getTipomovimiento(
            @PathVariable final Long idtipomovimiento) {
        return ResponseEntity.ok(tipomovimientoService.get(idtipomovimiento));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTipomovimiento(
            @RequestBody @Valid final TipomovimientoDTO tipomovimientoDTO) {
        return new ResponseEntity<>(tipomovimientoService.create(tipomovimientoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idtipomovimiento}")
    public ResponseEntity<Void> updateTipomovimiento(@PathVariable final Long idtipomovimiento,
            @RequestBody @Valid final TipomovimientoDTO tipomovimientoDTO) {
        tipomovimientoService.update(idtipomovimiento, tipomovimientoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idtipomovimiento}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTipomovimiento(@PathVariable final Long idtipomovimiento) {
        tipomovimientoService.delete(idtipomovimiento);
        return ResponseEntity.noContent().build();
    }

}
