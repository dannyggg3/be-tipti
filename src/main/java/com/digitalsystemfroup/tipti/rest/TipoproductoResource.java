package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.TipoproductoDTO;
import com.digitalsystemfroup.tipti.service.TipoproductoService;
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
@RequestMapping(value = "/api/tipoproductos", produces = MediaType.APPLICATION_JSON_VALUE)
public class TipoproductoResource {

    private final TipoproductoService tipoproductoService;

    public TipoproductoResource(final TipoproductoService tipoproductoService) {
        this.tipoproductoService = tipoproductoService;
    }

    @GetMapping
    public ResponseEntity<List<TipoproductoDTO>> getAllTipoproductos() {
        return ResponseEntity.ok(tipoproductoService.findAll());
    }

    @GetMapping("/{idtipoproducto}")
    public ResponseEntity<TipoproductoDTO> getTipoproducto(
            @PathVariable final Long idtipoproducto) {
        return ResponseEntity.ok(tipoproductoService.get(idtipoproducto));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTipoproducto(
            @RequestBody @Valid final TipoproductoDTO tipoproductoDTO) {
        return new ResponseEntity<>(tipoproductoService.create(tipoproductoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idtipoproducto}")
    public ResponseEntity<Void> updateTipoproducto(@PathVariable final Long idtipoproducto,
            @RequestBody @Valid final TipoproductoDTO tipoproductoDTO) {
        tipoproductoService.update(idtipoproducto, tipoproductoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idtipoproducto}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTipoproducto(@PathVariable final Long idtipoproducto) {
        tipoproductoService.delete(idtipoproducto);
        return ResponseEntity.noContent().build();
    }

}
