package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.ProductoDTO;
import com.digitalsystemfroup.tipti.service.ProductoService;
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
@RequestMapping(value = "/api/productos", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProductoResource {

    private final ProductoService productoService;

    public ProductoResource(final ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getAllProductos() {
        return ResponseEntity.ok(productoService.findAll());
    }

    @GetMapping("/{idproducto}")
    public ResponseEntity<ProductoDTO> getProducto(@PathVariable final Long idproducto) {
        return ResponseEntity.ok(productoService.get(idproducto));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createProducto(@RequestBody @Valid final ProductoDTO productoDTO) {
        return new ResponseEntity<>(productoService.create(productoDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idproducto}")
    public ResponseEntity<Void> updateProducto(@PathVariable final Long idproducto,
            @RequestBody @Valid final ProductoDTO productoDTO) {
        productoService.update(idproducto, productoDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idproducto}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteProducto(@PathVariable final Long idproducto) {
        productoService.delete(idproducto);
        return ResponseEntity.noContent().build();
    }

}