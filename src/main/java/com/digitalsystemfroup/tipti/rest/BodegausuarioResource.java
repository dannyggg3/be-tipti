package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.BodegausuarioDTO;
import com.digitalsystemfroup.tipti.service.BodegausuarioService;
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
@RequestMapping(value = "/api/bodegausuarios", produces = MediaType.APPLICATION_JSON_VALUE)
public class BodegausuarioResource {

    private final BodegausuarioService bodegausuarioService;

    public BodegausuarioResource(final BodegausuarioService bodegausuarioService) {
        this.bodegausuarioService = bodegausuarioService;
    }

    @GetMapping
    public ResponseEntity<List<BodegausuarioDTO>> getAllBodegausuarios() {
        return ResponseEntity.ok(bodegausuarioService.findAll());
    }

    @GetMapping("/{idbodegausuario}")
    public ResponseEntity<BodegausuarioDTO> getBodegausuario(
            @PathVariable final Long idbodegausuario) {
        return ResponseEntity.ok(bodegausuarioService.get(idbodegausuario));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createBodegausuario(
            @RequestBody @Valid final BodegausuarioDTO bodegausuarioDTO) {
        return new ResponseEntity<>(bodegausuarioService.create(bodegausuarioDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idbodegausuario}")
    public ResponseEntity<Void> updateBodegausuario(@PathVariable final Long idbodegausuario,
            @RequestBody @Valid final BodegausuarioDTO bodegausuarioDTO) {
        bodegausuarioService.update(idbodegausuario, bodegausuarioDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idbodegausuario}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteBodegausuario(@PathVariable final Long idbodegausuario) {
        bodegausuarioService.delete(idbodegausuario);
        return ResponseEntity.noContent().build();
    }

}
