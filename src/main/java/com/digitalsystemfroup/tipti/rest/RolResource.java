package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.RolDTO;
import com.digitalsystemfroup.tipti.service.RolService;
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
@RequestMapping(value = "/api/rols", produces = MediaType.APPLICATION_JSON_VALUE)
public class RolResource {

    private final RolService rolService;

    public RolResource(final RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public ResponseEntity<List<RolDTO>> getAllRols() {
        return ResponseEntity.ok(rolService.findAll());
    }

    @GetMapping("/{idrol}")
    public ResponseEntity<RolDTO> getRol(@PathVariable final Long idrol) {
        return ResponseEntity.ok(rolService.get(idrol));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createRol(@RequestBody @Valid final RolDTO rolDTO) {
        return new ResponseEntity<>(rolService.create(rolDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idrol}")
    public ResponseEntity<Void> updateRol(@PathVariable final Long idrol,
            @RequestBody @Valid final RolDTO rolDTO) {
        rolService.update(idrol, rolDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idrol}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteRol(@PathVariable final Long idrol) {
        rolService.delete(idrol);
        return ResponseEntity.noContent().build();
    }

}
