package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.request.productos.CreateInventarioREQUEST;
import com.digitalsystemfroup.tipti.model.IngresaOrdenDTO;
import com.digitalsystemfroup.tipti.model.OrdenDTO;
import com.digitalsystemfroup.tipti.service.OrdenService;
import com.digitalsystemfroup.tipti.utils.EcReturn;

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
@RequestMapping(value = "/api/ordens", produces = MediaType.APPLICATION_JSON_VALUE)
public class OrdenResource {

    private final OrdenService ordenService;

    public OrdenResource(final OrdenService ordenService) {
        this.ordenService = ordenService;
    }

    @GetMapping
    public ResponseEntity<List<OrdenDTO>> getAllOrdens() {
        return ResponseEntity.ok(ordenService.findAll());
    }

    @GetMapping("/{idorden}")
    public ResponseEntity<OrdenDTO> getOrden(@PathVariable final Long idorden) {
        return ResponseEntity.ok(ordenService.get(idorden));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createOrden(@RequestBody @Valid final OrdenDTO ordenDTO) {
        return new ResponseEntity<>(ordenService.create(ordenDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idorden}")
    public ResponseEntity<Void> updateOrden(@PathVariable final Long idorden,
            @RequestBody @Valid final OrdenDTO ordenDTO) {
        ordenService.update(idorden, ordenDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idorden}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteOrden(@PathVariable final Long idorden) {
        ordenService.delete(idorden);
        return ResponseEntity.noContent().build();
    }
    
    
    
    @PostMapping("ingrersar")
    
  	public EcReturn createInventario(@RequestBody @Valid final IngresaOrdenDTO productsItems){
    	return ordenService.crearOrden(productsItems);
    }

}
