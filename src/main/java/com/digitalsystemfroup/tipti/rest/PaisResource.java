package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.PaisDTO;
import com.digitalsystemfroup.tipti.service.PaisService;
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
@RequestMapping(value = "/api/paiss", produces = MediaType.APPLICATION_JSON_VALUE)
public class PaisResource {

    private final PaisService paisService;

    public PaisResource(final PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    public ResponseEntity<List<PaisDTO>> getAllPaiss() {
        return ResponseEntity.ok(paisService.findAll());
    }

    @GetMapping("/{idpais}")
    public ResponseEntity<PaisDTO> getPais(@PathVariable final Long idpais) {
        return ResponseEntity.ok(paisService.get(idpais));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createPais(@RequestBody @Valid final PaisDTO paisDTO) {
        return new ResponseEntity<>(paisService.create(paisDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idpais}")
    public ResponseEntity<Void> updatePais(@PathVariable final Long idpais,
            @RequestBody @Valid final PaisDTO paisDTO) {
        paisService.update(idpais, paisDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idpais}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deletePais(@PathVariable final Long idpais) {
        paisService.delete(idpais);
        return ResponseEntity.noContent().build();
    }

}
