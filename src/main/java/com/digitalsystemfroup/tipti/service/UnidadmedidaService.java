package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Unidadmedida;
import com.digitalsystemfroup.tipti.model.UnidadmedidaDTO;
import com.digitalsystemfroup.tipti.repos.UnidadmedidaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class UnidadmedidaService {

    private final UnidadmedidaRepository unidadmedidaRepository;

    public UnidadmedidaService(final UnidadmedidaRepository unidadmedidaRepository) {
        this.unidadmedidaRepository = unidadmedidaRepository;
    }

    public List<UnidadmedidaDTO> findAll() {
        return unidadmedidaRepository.findAll(Sort.by("idunidadmedida"))
                .stream()
                .map(unidadmedida -> mapToDTO(unidadmedida, new UnidadmedidaDTO()))
                .collect(Collectors.toList());
    }

    public UnidadmedidaDTO get(final Long idunidadmedida) {
        return unidadmedidaRepository.findById(idunidadmedida)
                .map(unidadmedida -> mapToDTO(unidadmedida, new UnidadmedidaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final UnidadmedidaDTO unidadmedidaDTO) {
        final Unidadmedida unidadmedida = new Unidadmedida();
        mapToEntity(unidadmedidaDTO, unidadmedida);
        return unidadmedidaRepository.save(unidadmedida).getIdunidadmedida();
    }

    public void update(final Long idunidadmedida, final UnidadmedidaDTO unidadmedidaDTO) {
        final Unidadmedida unidadmedida = unidadmedidaRepository.findById(idunidadmedida)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(unidadmedidaDTO, unidadmedida);
        unidadmedidaRepository.save(unidadmedida);
    }

    public void delete(final Long idunidadmedida) {
        unidadmedidaRepository.deleteById(idunidadmedida);
    }

    private UnidadmedidaDTO mapToDTO(final Unidadmedida unidadmedida,
            final UnidadmedidaDTO unidadmedidaDTO) {
        unidadmedidaDTO.setIdunidadmedida(unidadmedida.getIdunidadmedida());
        unidadmedidaDTO.setCodigo(unidadmedida.getCodigo());
        unidadmedidaDTO.setNombre(unidadmedida.getNombre());
        unidadmedidaDTO.setDescripcion(unidadmedida.getDescripcion());
        unidadmedidaDTO.setEstado(unidadmedida.getEstado());
        unidadmedidaDTO.setIdempresasucursal(unidadmedida.getIdempresasucursal());
        unidadmedidaDTO.setFecharegistro(unidadmedida.getFecharegistro().toString());
        unidadmedidaDTO.setFechamodificacion(unidadmedida.getFechamodificacion().toString());
        unidadmedidaDTO.setIdusuariocrea(unidadmedida.getIdusuariocrea());
        unidadmedidaDTO.setIdusuariomodifica(unidadmedida.getIdusuariomodifica());
        unidadmedidaDTO.setIplog(unidadmedida.getIplog());
        return unidadmedidaDTO;
    }

    private Unidadmedida mapToEntity(final UnidadmedidaDTO unidadmedidaDTO,
            final Unidadmedida unidadmedida) {
        unidadmedida.setCodigo(unidadmedidaDTO.getCodigo());
        unidadmedida.setNombre(unidadmedidaDTO.getNombre());
        unidadmedida.setDescripcion(unidadmedidaDTO.getDescripcion());
        unidadmedida.setEstado(unidadmedidaDTO.getEstado());
        unidadmedida.setIdempresasucursal(unidadmedidaDTO.getIdempresasucursal());
        unidadmedida.setFecharegistro(OffsetDateTime.parse(unidadmedidaDTO.getFecharegistro().toString()));
        unidadmedida.setFechamodificacion(OffsetDateTime.parse(unidadmedidaDTO.getFechamodificacion().toString()));
        unidadmedida.setIdusuariocrea(unidadmedidaDTO.getIdusuariocrea());
        unidadmedida.setIdusuariomodifica(unidadmedidaDTO.getIdusuariomodifica());
        unidadmedida.setIplog(unidadmedidaDTO.getIplog());
        return unidadmedida;
    }

}
