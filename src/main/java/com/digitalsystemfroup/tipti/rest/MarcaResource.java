package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.MarcaDTO;
import com.digitalsystemfroup.tipti.service.MarcaService;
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
@RequestMapping(value = "/api/marcas", produces = MediaType.APPLICATION_JSON_VALUE)
public class MarcaResource {

    private final MarcaService marcaService;

    public MarcaResource(final MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public ResponseEntity<List<MarcaDTO>> getAllMarcas() {
        return ResponseEntity.ok(marcaService.findAll());
    }

    @GetMapping("/{idmarca}")
    public ResponseEntity<MarcaDTO> getMarca(@PathVariable final Long idmarca) {
        return ResponseEntity.ok(marcaService.get(idmarca));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createMarca(@RequestBody @Valid final MarcaDTO marcaDTO) {
        return new ResponseEntity<>(marcaService.create(marcaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idmarca}")
    public ResponseEntity<Void> updateMarca(@PathVariable final Long idmarca,
            @RequestBody @Valid final MarcaDTO marcaDTO) {
        marcaService.update(idmarca, marcaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idmarca}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteMarca(@PathVariable final Long idmarca) {
        marcaService.delete(idmarca);
        return ResponseEntity.noContent().build();
    }

}
