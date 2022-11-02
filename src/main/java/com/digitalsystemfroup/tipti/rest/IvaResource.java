package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.IvaDTO;
import com.digitalsystemfroup.tipti.service.IvaService;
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
@RequestMapping(value = "/api/ivas", produces = MediaType.APPLICATION_JSON_VALUE)
public class IvaResource {

    private final IvaService ivaService;

    public IvaResource(final IvaService ivaService) {
        this.ivaService = ivaService;
    }

    @GetMapping
    public ResponseEntity<List<IvaDTO>> getAllIvas() {
        return ResponseEntity.ok(ivaService.findAll());
    }

    @GetMapping("/{idiva}")
    public ResponseEntity<IvaDTO> getIva(@PathVariable final Long idiva) {
        return ResponseEntity.ok(ivaService.get(idiva));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createIva(@RequestBody @Valid final IvaDTO ivaDTO) {
        return new ResponseEntity<>(ivaService.create(ivaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idiva}")
    public ResponseEntity<Void> updateIva(@PathVariable final Long idiva,
            @RequestBody @Valid final IvaDTO ivaDTO) {
        ivaService.update(idiva, ivaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idiva}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteIva(@PathVariable final Long idiva) {
        ivaService.delete(idiva);
        return ResponseEntity.noContent().build();
    }

}
