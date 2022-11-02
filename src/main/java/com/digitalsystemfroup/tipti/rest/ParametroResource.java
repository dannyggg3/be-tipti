package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.ParametroDTO;
import com.digitalsystemfroup.tipti.service.ParametroService;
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
@RequestMapping(value = "/api/parametros", produces = MediaType.APPLICATION_JSON_VALUE)
public class ParametroResource {

    private final ParametroService parametroService;

    public ParametroResource(final ParametroService parametroService) {
        this.parametroService = parametroService;
    }

    @GetMapping
    public ResponseEntity<List<ParametroDTO>> getAllParametros() {
        return ResponseEntity.ok(parametroService.findAll());
    }

    @GetMapping("/{idparametro}")
    public ResponseEntity<ParametroDTO> getParametro(@PathVariable final Long idparametro) {
        return ResponseEntity.ok(parametroService.get(idparametro));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createParametro(
            @RequestBody @Valid final ParametroDTO parametroDTO) {
        return new ResponseEntity<>(parametroService.create(parametroDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idparametro}")
    public ResponseEntity<Void> updateParametro(@PathVariable final Long idparametro,
            @RequestBody @Valid final ParametroDTO parametroDTO) {
        parametroService.update(idparametro, parametroDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idparametro}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteParametro(@PathVariable final Long idparametro) {
        parametroService.delete(idparametro);
        return ResponseEntity.noContent().build();
    }

}
