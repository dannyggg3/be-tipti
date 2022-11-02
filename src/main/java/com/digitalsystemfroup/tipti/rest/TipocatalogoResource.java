package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.TipocatalogoDTO;
import com.digitalsystemfroup.tipti.service.TipocatalogoService;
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
@RequestMapping(value = "/api/tipocatalogos", produces = MediaType.APPLICATION_JSON_VALUE)
public class TipocatalogoResource {

    private final TipocatalogoService tipocatalogoService;

    public TipocatalogoResource(final TipocatalogoService tipocatalogoService) {
        this.tipocatalogoService = tipocatalogoService;
    }

    @GetMapping
    public ResponseEntity<List<TipocatalogoDTO>> getAllTipocatalogos() {
        return ResponseEntity.ok(tipocatalogoService.findAll());
    }

    @GetMapping("/{idtipocatalogo}")
    public ResponseEntity<TipocatalogoDTO> getTipocatalogo(
            @PathVariable final Long idtipocatalogo) {
        return ResponseEntity.ok(tipocatalogoService.get(idtipocatalogo));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTipocatalogo(
            @RequestBody @Valid final TipocatalogoDTO tipocatalogoDTO) {
        return new ResponseEntity<>(tipocatalogoService.create(tipocatalogoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idtipocatalogo}")
    public ResponseEntity<Void> updateTipocatalogo(@PathVariable final Long idtipocatalogo,
            @RequestBody @Valid final TipocatalogoDTO tipocatalogoDTO) {
        tipocatalogoService.update(idtipocatalogo, tipocatalogoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idtipocatalogo}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTipocatalogo(@PathVariable final Long idtipocatalogo) {
        tipocatalogoService.delete(idtipocatalogo);
        return ResponseEntity.noContent().build();
    }

}
