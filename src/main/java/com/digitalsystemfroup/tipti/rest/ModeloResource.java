package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.ModeloDTO;
import com.digitalsystemfroup.tipti.service.ModeloService;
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
@RequestMapping(value = "/api/modelos", produces = MediaType.APPLICATION_JSON_VALUE)
public class ModeloResource {

    private final ModeloService modeloService;

    public ModeloResource(final ModeloService modeloService) {
        this.modeloService = modeloService;
    }

    @GetMapping
    public ResponseEntity<List<ModeloDTO>> getAllModelos() {
        return ResponseEntity.ok(modeloService.findAll());
    }

    @GetMapping("/{idmodelo}")
    public ResponseEntity<ModeloDTO> getModelo(@PathVariable final Long idmodelo) {
        return ResponseEntity.ok(modeloService.get(idmodelo));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createModelo(@RequestBody @Valid final ModeloDTO modeloDTO) {
        return new ResponseEntity<>(modeloService.create(modeloDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idmodelo}")
    public ResponseEntity<Void> updateModelo(@PathVariable final Long idmodelo,
            @RequestBody @Valid final ModeloDTO modeloDTO) {
        modeloService.update(idmodelo, modeloDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idmodelo}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteModelo(@PathVariable final Long idmodelo) {
        modeloService.delete(idmodelo);
        return ResponseEntity.noContent().build();
    }

}
