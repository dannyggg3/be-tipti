package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.SaldobodegaitemDTO;
import com.digitalsystemfroup.tipti.service.SaldobodegaitemService;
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
@RequestMapping(value = "/api/saldobodegaitems", produces = MediaType.APPLICATION_JSON_VALUE)
public class SaldobodegaitemResource {

    private final SaldobodegaitemService saldobodegaitemService;

    public SaldobodegaitemResource(final SaldobodegaitemService saldobodegaitemService) {
        this.saldobodegaitemService = saldobodegaitemService;
    }

    @GetMapping
    public ResponseEntity<List<SaldobodegaitemDTO>> getAllSaldobodegaitems() {
        return ResponseEntity.ok(saldobodegaitemService.findAll());
    }

    @GetMapping("/{idsaldobodegaitem}")
    public ResponseEntity<SaldobodegaitemDTO> getSaldobodegaitem(
            @PathVariable final Long idsaldobodegaitem) {
        return ResponseEntity.ok(saldobodegaitemService.get(idsaldobodegaitem));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createSaldobodegaitem(
            @RequestBody @Valid final SaldobodegaitemDTO saldobodegaitemDTO) {
        return new ResponseEntity<>(saldobodegaitemService.create(saldobodegaitemDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idsaldobodegaitem}")
    public ResponseEntity<Void> updateSaldobodegaitem(@PathVariable final Long idsaldobodegaitem,
            @RequestBody @Valid final SaldobodegaitemDTO saldobodegaitemDTO) {
        saldobodegaitemService.update(idsaldobodegaitem, saldobodegaitemDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idsaldobodegaitem}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteSaldobodegaitem(@PathVariable final Long idsaldobodegaitem) {
        saldobodegaitemService.delete(idsaldobodegaitem);
        return ResponseEntity.noContent().build();
    }

}
