package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.CuentacorreoDTO;
import com.digitalsystemfroup.tipti.service.CuentacorreoService;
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
@RequestMapping(value = "/api/cuentacorreos", produces = MediaType.APPLICATION_JSON_VALUE)
public class CuentacorreoResource {

    private final CuentacorreoService cuentacorreoService;

    public CuentacorreoResource(final CuentacorreoService cuentacorreoService) {
        this.cuentacorreoService = cuentacorreoService;
    }

    @GetMapping
    public ResponseEntity<List<CuentacorreoDTO>> getAllCuentacorreos() {
        return ResponseEntity.ok(cuentacorreoService.findAll());
    }

    @GetMapping("/{idcuentacorreo}")
    public ResponseEntity<CuentacorreoDTO> getCuentacorreo(
            @PathVariable final Long idcuentacorreo) {
        return ResponseEntity.ok(cuentacorreoService.get(idcuentacorreo));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createCuentacorreo(
            @RequestBody @Valid final CuentacorreoDTO cuentacorreoDTO) {
        return new ResponseEntity<>(cuentacorreoService.create(cuentacorreoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idcuentacorreo}")
    public ResponseEntity<Void> updateCuentacorreo(@PathVariable final Long idcuentacorreo,
            @RequestBody @Valid final CuentacorreoDTO cuentacorreoDTO) {
        cuentacorreoService.update(idcuentacorreo, cuentacorreoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idcuentacorreo}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteCuentacorreo(@PathVariable final Long idcuentacorreo) {
        cuentacorreoService.delete(idcuentacorreo);
        return ResponseEntity.noContent().build();
    }

}
