package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.RolusuarioDTO;
import com.digitalsystemfroup.tipti.service.RolusuarioService;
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
@RequestMapping(value = "/api/rolusuarios", produces = MediaType.APPLICATION_JSON_VALUE)
public class RolusuarioResource {

    private final RolusuarioService rolusuarioService;

    public RolusuarioResource(final RolusuarioService rolusuarioService) {
        this.rolusuarioService = rolusuarioService;
    }

    @GetMapping
    public ResponseEntity<List<RolusuarioDTO>> getAllRolusuarios() {
        return ResponseEntity.ok(rolusuarioService.findAll());
    }

    @GetMapping("/{idrolusuario}")
    public ResponseEntity<RolusuarioDTO> getRolusuario(@PathVariable final Long idrolusuario) {
        return ResponseEntity.ok(rolusuarioService.get(idrolusuario));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createRolusuario(
            @RequestBody @Valid final RolusuarioDTO rolusuarioDTO) {
        return new ResponseEntity<>(rolusuarioService.create(rolusuarioDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idrolusuario}")
    public ResponseEntity<Void> updateRolusuario(@PathVariable final Long idrolusuario,
            @RequestBody @Valid final RolusuarioDTO rolusuarioDTO) {
        rolusuarioService.update(idrolusuario, rolusuarioDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idrolusuario}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteRolusuario(@PathVariable final Long idrolusuario) {
        rolusuarioService.delete(idrolusuario);
        return ResponseEntity.noContent().build();
    }

}
