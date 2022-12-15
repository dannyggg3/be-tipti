package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.request.CreateProveedorREQUEST;
import com.digitalsystemfroup.request.productos.CreateInventarioREQUEST;
import com.digitalsystemfroup.request.productos.CreateProductsItemsREQUEST;
import com.digitalsystemfroup.tipti.model.ActualizarSaldoDTO;
import com.digitalsystemfroup.tipti.model.ConsultaItemsDTO;
import com.digitalsystemfroup.tipti.model.DesactivarItemDTO;
import com.digitalsystemfroup.tipti.model.ItemDTO;
import com.digitalsystemfroup.tipti.service.ItemService;
import com.digitalsystemfroup.tipti.utils.EcReturn;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import javax.validation.Valid;

import org.springdoc.core.converters.models.Pageable;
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
@RequestMapping(value = "/api/items", produces = MediaType.APPLICATION_JSON_VALUE)
public class ItemResource {

    private final ItemService itemService;

    public ItemResource(final ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<List<ItemDTO>> getAllItems() {
        return ResponseEntity.ok(itemService.findAll());
    }

    @GetMapping("/{iditem}")
    public ResponseEntity<ItemDTO> getItem(@PathVariable final Long iditem) {
        return ResponseEntity.ok(itemService.get(iditem));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createItem(@RequestBody @Valid final ItemDTO itemDTO) {
        return new ResponseEntity<>(itemService.create(itemDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{iditem}")
    public ResponseEntity<Void> updateItem(@PathVariable final Long iditem,
            @RequestBody @Valid final ItemDTO itemDTO) {
        itemService.update(iditem, itemDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{iditem}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteItem(@PathVariable final Long iditem) {
        itemService.delete(iditem);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("create")
    
	  	public EcReturn createUser(@RequestBody @Valid final CreateProductsItemsREQUEST productsItems){
	    	return itemService.createProductsItems(productsItems);
	 }
    
    @PostMapping("inventario")
    
  	public EcReturn createInventario(@RequestBody @Valid final CreateInventarioREQUEST productsItems){
    	return itemService.createInventario(productsItems);
 }
    
	 @PostMapping("actualizarItems")
	    
	  	public EcReturn actualizarItems(@RequestBody @Valid final ActualizarSaldoDTO productsItems){
	    	return itemService.actualizarItems(productsItems);
	 }
	 
	 @PostMapping("desactivarItems")
	    
	  	public EcReturn desactivarItems(@RequestBody @Valid final DesactivarItemDTO productsItems){
	    	return itemService.desactivarItems(productsItems);
	 }

     @PostMapping("itemsCategorias")
     
     public EcReturn itemsCategorias(@RequestBody @Valid final ConsultaItemsDTO consulta,org.springframework.data.domain.Pageable pageable){
       return itemService.itemsCategorias(consulta,pageable);
    }

}
