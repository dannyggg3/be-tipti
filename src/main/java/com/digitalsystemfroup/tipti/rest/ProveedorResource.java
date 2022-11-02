package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.request.CreateProveedorREQUEST;
import com.digitalsystemfroup.request.CreteUserREQUEST;
import com.digitalsystemfroup.tipti.model.ProveedorDTO;
import com.digitalsystemfroup.tipti.service.ProveedorService;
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
@RequestMapping(value = "/api/proveedors", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProveedorResource {

    private final ProveedorService proveedorService;

    public ProveedorResource(final ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public ResponseEntity<List<ProveedorDTO>> getAllProveedors() {
        return ResponseEntity.ok(proveedorService.findAll());
    }

    @GetMapping("/{idproveedor}")
    public ResponseEntity<ProveedorDTO> getProveedor(@PathVariable final Long idproveedor) {
        return ResponseEntity.ok(proveedorService.get(idproveedor));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createProveedor(
            @RequestBody @Valid final ProveedorDTO proveedorDTO) {
        return new ResponseEntity<>(proveedorService.create(proveedorDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idproveedor}")
    public ResponseEntity<Void> updateProveedor(@PathVariable final Long idproveedor,
            @RequestBody @Valid final ProveedorDTO proveedorDTO) {
        proveedorService.update(idproveedor, proveedorDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idproveedor}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteProveedor(@PathVariable final Long idproveedor) {
        proveedorService.delete(idproveedor);
        return ResponseEntity.noContent().build();
    }
    

	 @PostMapping("create")
	    
	  	public EcReturn createUser(@RequestBody @Valid final CreateProveedorREQUEST proveedorDTO){
	    	return proveedorService.createProveedor(proveedorDTO);
	 }

}
