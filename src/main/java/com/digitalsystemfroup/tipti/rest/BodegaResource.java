package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.BodegaDTO;
import com.digitalsystemfroup.tipti.service.BodegaService;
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
@RequestMapping(value = "/api/bodegas", produces = MediaType.APPLICATION_JSON_VALUE)
public class BodegaResource {

    private final BodegaService bodegaService;

    public BodegaResource(final BodegaService bodegaService) {
        this.bodegaService = bodegaService;
    }

    @GetMapping
    public ResponseEntity<List<BodegaDTO>> getAllBodegas() {
        return ResponseEntity.ok(bodegaService.findAll());
    }

    @GetMapping("/{idbodega}")
    public ResponseEntity<BodegaDTO> getBodega(@PathVariable final Long idbodega) {
        return ResponseEntity.ok(bodegaService.get(idbodega));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createBodega(@RequestBody @Valid final BodegaDTO bodegaDTO) {
        return new ResponseEntity<>(bodegaService.create(bodegaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idbodega}")
    public ResponseEntity<Void> updateBodega(@PathVariable final Long idbodega,
            @RequestBody @Valid final BodegaDTO bodegaDTO) {
        bodegaService.update(idbodega, bodegaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idbodega}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteBodega(@PathVariable final Long idbodega) {
        bodegaService.delete(idbodega);
        return ResponseEntity.noContent().build();
    }

}
