package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.ModuloDTO;
import com.digitalsystemfroup.tipti.service.ModuloService;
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
@RequestMapping(value = "/api/modulos", produces = MediaType.APPLICATION_JSON_VALUE)
public class ModuloResource {

    private final ModuloService moduloService;

    public ModuloResource(final ModuloService moduloService) {
        this.moduloService = moduloService;
    }

    @GetMapping
    public ResponseEntity<List<ModuloDTO>> getAllModulos() {
        return ResponseEntity.ok(moduloService.findAll());
    }

    @GetMapping("/{idmodulo}")
    public ResponseEntity<ModuloDTO> getModulo(@PathVariable final Long idmodulo) {
        return ResponseEntity.ok(moduloService.get(idmodulo));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createModulo(@RequestBody @Valid final ModuloDTO moduloDTO) {
        return new ResponseEntity<>(moduloService.create(moduloDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idmodulo}")
    public ResponseEntity<Void> updateModulo(@PathVariable final Long idmodulo,
            @RequestBody @Valid final ModuloDTO moduloDTO) {
        moduloService.update(idmodulo, moduloDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idmodulo}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteModulo(@PathVariable final Long idmodulo) {
        moduloService.delete(idmodulo);
        return ResponseEntity.noContent().build();
    }

}
