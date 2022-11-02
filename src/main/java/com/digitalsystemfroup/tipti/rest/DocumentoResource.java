package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.DocumentoDTO;
import com.digitalsystemfroup.tipti.service.DocumentoService;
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
@RequestMapping(value = "/api/documentos", produces = MediaType.APPLICATION_JSON_VALUE)
public class DocumentoResource {

    private final DocumentoService documentoService;

    public DocumentoResource(final DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    @GetMapping
    public ResponseEntity<List<DocumentoDTO>> getAllDocumentos() {
        return ResponseEntity.ok(documentoService.findAll());
    }

    @GetMapping("/{iddocumento}")
    public ResponseEntity<DocumentoDTO> getDocumento(@PathVariable final Long iddocumento) {
        return ResponseEntity.ok(documentoService.get(iddocumento));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createDocumento(
            @RequestBody @Valid final DocumentoDTO documentoDTO) {
        return new ResponseEntity<>(documentoService.create(documentoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{iddocumento}")
    public ResponseEntity<Void> updateDocumento(@PathVariable final Long iddocumento,
            @RequestBody @Valid final DocumentoDTO documentoDTO) {
        documentoService.update(iddocumento, documentoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{iddocumento}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteDocumento(@PathVariable final Long iddocumento) {
        documentoService.delete(iddocumento);
        return ResponseEntity.noContent().build();
    }

}
