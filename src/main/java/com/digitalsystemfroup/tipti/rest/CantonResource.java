package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.CantonDTO;
import com.digitalsystemfroup.tipti.service.CantonService;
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
@RequestMapping(value = "/api/cantons", produces = MediaType.APPLICATION_JSON_VALUE)
public class CantonResource {

    private final CantonService cantonService;

    public CantonResource(final CantonService cantonService) {
        this.cantonService = cantonService;
    }

    @GetMapping
    public ResponseEntity<List<CantonDTO>> getAllCantons() {
        return ResponseEntity.ok(cantonService.findAll());
    }

    @GetMapping("/{idcanton}")
    public ResponseEntity<CantonDTO> getCanton(@PathVariable final Long idcanton) {
        return ResponseEntity.ok(cantonService.get(idcanton));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createCanton(@RequestBody @Valid final CantonDTO cantonDTO) {
        return new ResponseEntity<>(cantonService.create(cantonDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idcanton}")
    public ResponseEntity<Void> updateCanton(@PathVariable final Long idcanton,
            @RequestBody @Valid final CantonDTO cantonDTO) {
        cantonService.update(idcanton, cantonDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idcanton}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteCanton(@PathVariable final Long idcanton) {
        cantonService.delete(idcanton);
        return ResponseEntity.noContent().build();
    }

}
