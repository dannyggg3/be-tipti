package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Sistema;
import com.digitalsystemfroup.tipti.model.SistemaDTO;
import com.digitalsystemfroup.tipti.repos.SistemaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class SistemaService {

    private final SistemaRepository sistemaRepository;

    public SistemaService(final SistemaRepository sistemaRepository) {
        this.sistemaRepository = sistemaRepository;
    }

    public List<SistemaDTO> findAll() {
        return sistemaRepository.findAll(Sort.by("idsistema"))
                .stream()
                .map(sistema -> mapToDTO(sistema, new SistemaDTO()))
                .collect(Collectors.toList());
    }

    public SistemaDTO get(final Long idsistema) {
        return sistemaRepository.findById(idsistema)
                .map(sistema -> mapToDTO(sistema, new SistemaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final SistemaDTO sistemaDTO) {
        final Sistema sistema = new Sistema();
        mapToEntity(sistemaDTO, sistema);
        return sistemaRepository.save(sistema).getIdsistema();
    }

    public void update(final Long idsistema, final SistemaDTO sistemaDTO) {
        final Sistema sistema = sistemaRepository.findById(idsistema)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(sistemaDTO, sistema);
        sistemaRepository.save(sistema);
    }

    public void delete(final Long idsistema) {
        sistemaRepository.deleteById(idsistema);
    }

    private SistemaDTO mapToDTO(final Sistema sistema, final SistemaDTO sistemaDTO) {
        sistemaDTO.setIdsistema(sistema.getIdsistema());
        sistemaDTO.setNombre(sistema.getNombre());
        sistemaDTO.setDescripcion(sistema.getDescripcion());
        sistemaDTO.setAlias(sistema.getAlias());
        sistemaDTO.setEstado(sistema.getEstado());
        sistemaDTO.setIdempresasucursal(sistema.getIdempresasucursal());
        sistemaDTO.setFechamodificacion(sistema.getFechamodificacion().toString());
        sistemaDTO.setFecharegistro(sistema.getFecharegistro().toString());
        sistemaDTO.setIdusuariolog(sistema.getIdusuariolog());
        sistemaDTO.setIplog(sistema.getIplog());
        return sistemaDTO;
    }

    private Sistema mapToEntity(final SistemaDTO sistemaDTO, final Sistema sistema) {
        sistema.setNombre(sistemaDTO.getNombre());
        sistema.setDescripcion(sistemaDTO.getDescripcion());
        sistema.setAlias(sistemaDTO.getAlias());
        sistema.setEstado(sistemaDTO.getEstado());
        sistema.setIdempresasucursal(sistemaDTO.getIdempresasucursal());
        sistema.setFechamodificacion(OffsetDateTime.parse(sistemaDTO.getFechamodificacion().toString()));
        sistema.setFecharegistro(OffsetDateTime.parse(sistemaDTO.getFecharegistro().toString()));
        sistema.setIdusuariolog(sistemaDTO.getIdusuariolog());
        sistema.setIplog(sistemaDTO.getIplog());
        return sistema;
    }

}
