package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.FotografiaitemDTO;
import com.digitalsystemfroup.tipti.service.FotografiaitemService;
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
@RequestMapping(value = "/api/fotografiaitems", produces = MediaType.APPLICATION_JSON_VALUE)
public class FotografiaitemResource {

    private final FotografiaitemService fotografiaitemService;

    public FotografiaitemResource(final FotografiaitemService fotografiaitemService) {
        this.fotografiaitemService = fotografiaitemService;
    }

    @GetMapping
    public ResponseEntity<List<FotografiaitemDTO>> getAllFotografiaitems() {
        return ResponseEntity.ok(fotografiaitemService.findAll());
    }

    @GetMapping("/{idfotografiaitem}")
    public ResponseEntity<FotografiaitemDTO> getFotografiaitem(
            @PathVariable final Long idfotografiaitem) {
        return ResponseEntity.ok(fotografiaitemService.get(idfotografiaitem));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createFotografiaitem(
            @RequestBody @Valid final FotografiaitemDTO fotografiaitemDTO) {
        return new ResponseEntity<>(fotografiaitemService.create(fotografiaitemDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idfotografiaitem}")
    public ResponseEntity<Void> updateFotografiaitem(@PathVariable final Long idfotografiaitem,
            @RequestBody @Valid final FotografiaitemDTO fotografiaitemDTO) {
        fotografiaitemService.update(idfotografiaitem, fotografiaitemDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idfotografiaitem}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteFotografiaitem(@PathVariable final Long idfotografiaitem) {
        fotografiaitemService.delete(idfotografiaitem);
        return ResponseEntity.noContent().build();
    }

}
