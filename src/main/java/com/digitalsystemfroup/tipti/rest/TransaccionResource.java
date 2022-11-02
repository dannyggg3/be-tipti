package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.TransaccionDTO;
import com.digitalsystemfroup.tipti.service.TransaccionService;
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
@RequestMapping(value = "/api/transaccions", produces = MediaType.APPLICATION_JSON_VALUE)
public class TransaccionResource {

    private final TransaccionService transaccionService;

    public TransaccionResource(final TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    @GetMapping
    public ResponseEntity<List<TransaccionDTO>> getAllTransaccions() {
        return ResponseEntity.ok(transaccionService.findAll());
    }

    @GetMapping("/{idtransaccion}")
    public ResponseEntity<TransaccionDTO> getTransaccion(@PathVariable final Long idtransaccion) {
        return ResponseEntity.ok(transaccionService.get(idtransaccion));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTransaccion(
            @RequestBody @Valid final TransaccionDTO transaccionDTO) {
        return new ResponseEntity<>(transaccionService.create(transaccionDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idtransaccion}")
    public ResponseEntity<Void> updateTransaccion(@PathVariable final Long idtransaccion,
            @RequestBody @Valid final TransaccionDTO transaccionDTO) {
        transaccionService.update(idtransaccion, transaccionDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idtransaccion}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTransaccion(@PathVariable final Long idtransaccion) {
        transaccionService.delete(idtransaccion);
        return ResponseEntity.noContent().build();
    }

}
