package com.digitalsystemfroup.tipti.rest;

import com.digitalsystemfroup.tipti.model.PersonaDTO;
import com.digitalsystemfroup.tipti.service.PersonaService;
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
@RequestMapping(value = "/api/personas", produces = MediaType.APPLICATION_JSON_VALUE)
public class PersonaResource {

    private final PersonaService personaService;

    public PersonaResource(final PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> getAllPersonas() {
        return ResponseEntity.ok(personaService.findAll());
    }

    @GetMapping("/{idpersona}")
    public ResponseEntity<PersonaDTO> getPersona(@PathVariable final Long idpersona) {
        return ResponseEntity.ok(personaService.get(idpersona));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createPersona(@RequestBody @Valid final PersonaDTO personaDTO) {
        return new ResponseEntity<>(personaService.create(personaDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{idpersona}")
    public ResponseEntity<Void> updatePersona(@PathVariable final Long idpersona,
            @RequestBody @Valid final PersonaDTO personaDTO) {
        personaService.update(idpersona, personaDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idpersona}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deletePersona(@PathVariable final Long idpersona) {
        personaService.delete(idpersona);
        return ResponseEntity.noContent().build();
    }

}
