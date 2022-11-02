package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.CatalogoDTO;
import com.digitalsystemfroup.tipti.service.CatalogoService;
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
@RequestMapping(value = "/api/catalogos", produces = MediaType.APPLICATION_JSON_VALUE)
public class CatalogoResource {

    private final CatalogoService catalogoService;

    public CatalogoResource(final CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @GetMapping
    public ResponseEntity<List<CatalogoDTO>> getAllCatalogos() {
        return ResponseEntity.ok(catalogoService.findAll());
    }

    @GetMapping("/{idcatalogo}")
    public ResponseEntity<CatalogoDTO> getCatalogo(@PathVariable final Long idcatalogo) {
        return ResponseEntity.ok(catalogoService.get(idcatalogo));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createCatalogo(@RequestBody @Valid final CatalogoDTO catalogoDTO) {
        return new ResponseEntity<>(catalogoService.create(catalogoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idcatalogo}")
    public ResponseEntity<Void> updateCatalogo(@PathVariable final Long idcatalogo,
            @RequestBody @Valid final CatalogoDTO catalogoDTO) {
        catalogoService.update(idcatalogo, catalogoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idcatalogo}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteCatalogo(@PathVariable final Long idcatalogo) {
        catalogoService.delete(idcatalogo);
        return ResponseEntity.noContent().build();
    }

}
