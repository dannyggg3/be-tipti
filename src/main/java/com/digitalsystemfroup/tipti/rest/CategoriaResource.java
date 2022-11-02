package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.CategoriaDTO;
import com.digitalsystemfroup.tipti.service.CategoriaService;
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
@RequestMapping(value = "/api/categorias", produces = MediaType.APPLICATION_JSON_VALUE)
public class CategoriaResource {

    private final CategoriaService categoriaService;

    public CategoriaResource(final CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> getAllCategorias() {
        return ResponseEntity.ok(categoriaService.findAll());
    }

    @GetMapping("/{idcategoria}")
    public ResponseEntity<CategoriaDTO> getCategoria(@PathVariable final Long idcategoria) {
        return ResponseEntity.ok(categoriaService.get(idcategoria));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createCategoria(
            @RequestBody @Valid final CategoriaDTO categoriaDTO) {
        return new ResponseEntity<>(categoriaService.create(categoriaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idcategoria}")
    public ResponseEntity<Void> updateCategoria(@PathVariable final Long idcategoria,
            @RequestBody @Valid final CategoriaDTO categoriaDTO) {
        categoriaService.update(idcategoria, categoriaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idcategoria}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteCategoria(@PathVariable final Long idcategoria) {
        categoriaService.delete(idcategoria);
        return ResponseEntity.noContent().build();
    }

}
