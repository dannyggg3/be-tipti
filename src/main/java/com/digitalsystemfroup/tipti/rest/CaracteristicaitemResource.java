package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.CaracteristicaitemDTO;
import com.digitalsystemfroup.tipti.service.CaracteristicaitemService;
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
@RequestMapping(value = "/api/caracteristicaitems", produces = MediaType.APPLICATION_JSON_VALUE)
public class CaracteristicaitemResource {

    private final CaracteristicaitemService caracteristicaitemService;

    public CaracteristicaitemResource(final CaracteristicaitemService caracteristicaitemService) {
        this.caracteristicaitemService = caracteristicaitemService;
    }

    @GetMapping
    public ResponseEntity<List<CaracteristicaitemDTO>> getAllCaracteristicaitems() {
        return ResponseEntity.ok(caracteristicaitemService.findAll());
    }

    @GetMapping("/{idcaracteristicaitem}")
    public ResponseEntity<CaracteristicaitemDTO> getCaracteristicaitem(
            @PathVariable final Long idcaracteristicaitem) {
        return ResponseEntity.ok(caracteristicaitemService.get(idcaracteristicaitem));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createCaracteristicaitem(
            @RequestBody @Valid final CaracteristicaitemDTO caracteristicaitemDTO) {
        return new ResponseEntity<>(caracteristicaitemService.create(caracteristicaitemDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idcaracteristicaitem}")
    public ResponseEntity<Void> updateCaracteristicaitem(
            @PathVariable final Long idcaracteristicaitem,
            @RequestBody @Valid final CaracteristicaitemDTO caracteristicaitemDTO) {
        caracteristicaitemService.update(idcaracteristicaitem, caracteristicaitemDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idcaracteristicaitem}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteCaracteristicaitem(
            @PathVariable final Long idcaracteristicaitem) {
        caracteristicaitemService.delete(idcaracteristicaitem);
        return ResponseEntity.noContent().build();
    }

}
