package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Pais;
import com.digitalsystemfroup.tipti.domain.Persona;
import com.digitalsystemfroup.tipti.model.PersonaDTO;
import com.digitalsystemfroup.tipti.repos.PaisRepository;
import com.digitalsystemfroup.tipti.repos.PersonaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class PersonaService {

    private final PersonaRepository personaRepository;
    private final PaisRepository paisRepository;

    public PersonaService(final PersonaRepository personaRepository,
            final PaisRepository paisRepository) {
        this.personaRepository = personaRepository;
        this.paisRepository = paisRepository;
    }

    public List<PersonaDTO> findAll() {
        return personaRepository.findAll(Sort.by("idpersona"))
                .stream()
                .map(persona -> mapToDTO(persona, new PersonaDTO()))
                .collect(Collectors.toList());
    }

    public PersonaDTO get(final Long idpersona) {
        return personaRepository.findById(idpersona)
                .map(persona -> mapToDTO(persona, new PersonaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final PersonaDTO personaDTO) {
        final Persona persona = new Persona();
        mapToEntity(personaDTO, persona);
        return personaRepository.save(persona).getIdpersona();
    }

    public void update(final Long idpersona, final PersonaDTO personaDTO) {
        final Persona persona = personaRepository.findById(idpersona)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(personaDTO, persona);
        personaRepository.save(persona);
    }

    public void delete(final Long idpersona) {
        personaRepository.deleteById(idpersona);
    }

     PersonaDTO mapToDTO(final Persona persona, final PersonaDTO personaDTO) {
        personaDTO.setIdpersona(persona.getIdpersona());
        personaDTO.setNombre(persona.getNombre());
        personaDTO.setTipopersona(persona.getTipopersona());
        personaDTO.setNombrecomercial(persona.getNombrecomercial());
        personaDTO.setRazonsocial(persona.getRazonsocial());
        personaDTO.setTipoidentificacion(persona.getTipoidentificacion());
        personaDTO.setIdentificacion(persona.getIdentificacion());
        personaDTO.setDireccion(persona.getDireccion());
        personaDTO.setIdprovincia(persona.getIdprovincia());
        personaDTO.setTelefono(persona.getTelefono());
        personaDTO.setMovil(persona.getMovil());
        personaDTO.setEmail(persona.getEmail());
        personaDTO.setFechanacimiento(persona.getFechanacimiento());
        personaDTO.setSexo(persona.getSexo());
        personaDTO.setGenero(persona.getGenero());
        personaDTO.setIdempresasucursal(persona.getIdempresasucursal());
        personaDTO.setFechamodificacion(persona.getFechamodificacion().toString());
        personaDTO.setFecharegistro(persona.getFecharegistro().toString());
        personaDTO.setIdusuariocrea(persona.getIdusuariocrea());
        personaDTO.setIplog(persona.getIplog());
        personaDTO.setIdusuariomodifica(persona.getIdusuariomodifica());
        personaDTO.setEstado(persona.getEstado());
        personaDTO.setApellidos(persona.getApellidos());
        personaDTO.setNombres(persona.getNombres());
        personaDTO.setCodigopostal(persona.getCodigopostal());
        personaDTO.setContactoemergencia(persona.getContactoemergencia());
        personaDTO.setCiudad(persona.getCiudad());
        personaDTO.setIdciudad(persona.getIdciudad());
        personaDTO.setTelefonoemergencia(persona.getTelefonoemergencia());
        personaDTO.setIdpais(persona.getIdpais() == null ? null : persona.getIdpais().getIdpais());
        return personaDTO;
    }

    Persona mapToEntity(final PersonaDTO personaDTO, final Persona persona) {
        persona.setNombre(personaDTO.getNombre());
        persona.setTipopersona(personaDTO.getTipopersona());
        persona.setNombrecomercial(personaDTO.getNombrecomercial());
        persona.setRazonsocial(personaDTO.getRazonsocial());
        persona.setTipoidentificacion(personaDTO.getTipoidentificacion());
        persona.setIdentificacion(personaDTO.getIdentificacion());
        persona.setDireccion(personaDTO.getDireccion());
        persona.setIdprovincia(personaDTO.getIdprovincia());
        persona.setTelefono(personaDTO.getTelefono());
        persona.setMovil(personaDTO.getMovil());
        persona.setEmail(personaDTO.getEmail());
        persona.setFechanacimiento(personaDTO.getFechanacimiento());
        persona.setSexo(personaDTO.getSexo());
        persona.setGenero(personaDTO.getGenero());
        persona.setIdempresasucursal(personaDTO.getIdempresasucursal());
        persona.setFechamodificacion(OffsetDateTime.parse(personaDTO.getFechamodificacion().toString()));
        persona.setFecharegistro(OffsetDateTime.parse(personaDTO.getFecharegistro().toString()));
        persona.setIdusuariocrea(personaDTO.getIdusuariocrea());
        persona.setIplog(personaDTO.getIplog());
        persona.setIdusuariomodifica(personaDTO.getIdusuariomodifica());
        persona.setEstado(personaDTO.getEstado());
        persona.setApellidos(personaDTO.getApellidos());
        persona.setNombres(personaDTO.getNombres());
        persona.setCodigopostal(personaDTO.getCodigopostal());
        persona.setContactoemergencia(personaDTO.getContactoemergencia());
        persona.setCiudad(personaDTO.getCiudad());
        persona.setIdciudad(personaDTO.getIdciudad());
        persona.setTelefonoemergencia(personaDTO.getTelefonoemergencia());
        final Pais idpais = personaDTO.getIdpais() == null ? null : paisRepository.findById(personaDTO.getIdpais())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idpais not found"));
        persona.setIdpais(idpais);
        return persona;
    }

    public boolean identificacionExists(final String identificacion) {
        return personaRepository.existsByIdentificacionIgnoreCase(identificacion);
    }

}
