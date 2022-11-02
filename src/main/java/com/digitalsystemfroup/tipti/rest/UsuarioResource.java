package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.UsuarioDTO;
import com.digitalsystemfroup.tipti.service.UsuarioService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import java.util.Locale;

import javax.validation.Valid;
import com.digitalsystemfroup.tipti.utils.EcReturn;
import com.digitalsystemfroup.request.CreteUserREQUEST;
import com.digitalsystemfroup.request.LoginREQUEST;
import com.digitalsystemfroup.tipti.exception.ExceptionHandling;


import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
public class UsuarioResource {

    private final UsuarioService usuarioService;

    public UsuarioResource(final UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> getAllUsuarios() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    @GetMapping("/{idusuario}")
    public ResponseEntity<UsuarioDTO> getUsuario(@PathVariable final Long idusuario) {
        return ResponseEntity.ok(usuarioService.get(idusuario));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createUsuario(@RequestBody @Valid final UsuarioDTO usuarioDTO) {
        return new ResponseEntity<>(usuarioService.create(usuarioDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idusuario}")
    public ResponseEntity<Void> updateUsuario(@PathVariable final Long idusuario,
            @RequestBody @Valid final UsuarioDTO usuarioDTO) {
        usuarioService.update(idusuario, usuarioDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idusuario}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteUsuario(@PathVariable final Long idusuario) {
        usuarioService.delete(idusuario);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("login")
    
  	public EcReturn loginClient(@RequestBody @Valid final LoginREQUEST usuarioDTO){
    	return usuarioService.login(usuarioDTO.getUsuario(),usuarioDTO.getClave());
    }
    
	 @PostMapping("create")
	    
	  	public EcReturn createUser(@RequestBody @Valid final CreteUserREQUEST usuarioDTO){
	    	return usuarioService.createUser(usuarioDTO);
	 }
  			
  		
  	} 


