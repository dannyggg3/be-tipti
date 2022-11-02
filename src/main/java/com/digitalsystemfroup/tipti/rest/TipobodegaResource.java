package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.TipobodegaDTO;
import com.digitalsystemfroup.tipti.service.TipobodegaService;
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
@RequestMapping(value = "/api/tipobodegas", produces = MediaType.APPLICATION_JSON_VALUE)
public class TipobodegaResource {

    private final TipobodegaService tipobodegaService;

    public TipobodegaResource(final TipobodegaService tipobodegaService) {
        this.tipobodegaService = tipobodegaService;
    }

    @GetMapping
    public ResponseEntity<List<TipobodegaDTO>> getAllTipobodegas() {
        return ResponseEntity.ok(tipobodegaService.findAll());
    }

    @GetMapping("/{idtipobodega}")
    public ResponseEntity<TipobodegaDTO> getTipobodega(@PathVariable final Long idtipobodega) {
        return ResponseEntity.ok(tipobodegaService.get(idtipobodega));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTipobodega(
            @RequestBody @Valid final TipobodegaDTO tipobodegaDTO) {
        return new ResponseEntity<>(tipobodegaService.create(tipobodegaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idtipobodega}")
    public ResponseEntity<Void> updateTipobodega(@PathVariable final Long idtipobodega,
            @RequestBody @Valid final TipobodegaDTO tipobodegaDTO) {
        tipobodegaService.update(idtipobodega, tipobodegaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idtipobodega}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTipobodega(@PathVariable final Long idtipobodega) {
        tipobodegaService.delete(idtipobodega);
        return ResponseEntity.noContent().build();
    }

}
