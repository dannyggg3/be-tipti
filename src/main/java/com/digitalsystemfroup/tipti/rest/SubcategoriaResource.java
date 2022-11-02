package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.SubcategoriaDTO;
import com.digitalsystemfroup.tipti.service.SubcategoriaService;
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
@RequestMapping(value = "/api/subcategorias", produces = MediaType.APPLICATION_JSON_VALUE)
public class SubcategoriaResource {

    private final SubcategoriaService subcategoriaService;

    public SubcategoriaResource(final SubcategoriaService subcategoriaService) {
        this.subcategoriaService = subcategoriaService;
    }

    @GetMapping
    public ResponseEntity<List<SubcategoriaDTO>> getAllSubcategorias() {
        return ResponseEntity.ok(subcategoriaService.findAll());
    }

    @GetMapping("/{idsubcategoria}")
    public ResponseEntity<SubcategoriaDTO> getSubcategoria(
            @PathVariable final Long idsubcategoria) {
        return ResponseEntity.ok(subcategoriaService.get(idsubcategoria));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createSubcategoria(
            @RequestBody @Valid final SubcategoriaDTO subcategoriaDTO) {
        return new ResponseEntity<>(subcategoriaService.create(subcategoriaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idsubcategoria}")
    public ResponseEntity<Void> updateSubcategoria(@PathVariable final Long idsubcategoria,
            @RequestBody @Valid final SubcategoriaDTO subcategoriaDTO) {
        subcategoriaService.update(idsubcategoria, subcategoriaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idsubcategoria}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteSubcategoria(@PathVariable final Long idsubcategoria) {
        subcategoriaService.delete(idsubcategoria);
        return ResponseEntity.noContent().build();
    }

}
