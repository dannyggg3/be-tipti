package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Tipomovimiento;
import com.digitalsystemfroup.tipti.model.TipomovimientoDTO;
import com.digitalsystemfroup.tipti.repos.TipomovimientoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class TipomovimientoService {

    private final TipomovimientoRepository tipomovimientoRepository;

    public TipomovimientoService(final TipomovimientoRepository tipomovimientoRepository) {
        this.tipomovimientoRepository = tipomovimientoRepository;
    }

    public List<TipomovimientoDTO> findAll() {
        return tipomovimientoRepository.findAll(Sort.by("idtipomovimiento"))
                .stream()
                .map(tipomovimiento -> mapToDTO(tipomovimiento, new TipomovimientoDTO()))
                .collect(Collectors.toList());
    }

    public TipomovimientoDTO get(final Long idtipomovimiento) {
        return tipomovimientoRepository.findById(idtipomovimiento)
                .map(tipomovimiento -> mapToDTO(tipomovimiento, new TipomovimientoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final TipomovimientoDTO tipomovimientoDTO) {
        final Tipomovimiento tipomovimiento = new Tipomovimiento();
        mapToEntity(tipomovimientoDTO, tipomovimiento);
        return tipomovimientoRepository.save(tipomovimiento).getIdtipomovimiento();
    }

    public void update(final Long idtipomovimiento, final TipomovimientoDTO tipomovimientoDTO) {
        final Tipomovimiento tipomovimiento = tipomovimientoRepository.findById(idtipomovimiento)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(tipomovimientoDTO, tipomovimiento);
        tipomovimientoRepository.save(tipomovimiento);
    }

    public void delete(final Long idtipomovimiento) {
        tipomovimientoRepository.deleteById(idtipomovimiento);
    }

    private TipomovimientoDTO mapToDTO(final Tipomovimiento tipomovimiento,
            final TipomovimientoDTO tipomovimientoDTO) {
        tipomovimientoDTO.setIdtipomovimiento(tipomovimiento.getIdtipomovimiento());
        tipomovimientoDTO.setNombre(tipomovimiento.getNombre());
        tipomovimientoDTO.setDescripcion(tipomovimiento.getDescripcion());
        tipomovimientoDTO.setCodigo(tipomovimiento.getCodigo());
        tipomovimientoDTO.setEstado(tipomovimiento.getEstado());
        tipomovimientoDTO.setIdempresasucursal(tipomovimiento.getIdempresasucursal());
        tipomovimientoDTO.setFecharegistro(tipomovimiento.getFecharegistro().toString());
        tipomovimientoDTO.setFechamodificacion(tipomovimiento.getFechamodificacion().toString());
        tipomovimientoDTO.setIdusuariocrea(tipomovimiento.getIdusuariocrea());
        tipomovimientoDTO.setIdusuariomodifica(tipomovimiento.getIdusuariomodifica());
        tipomovimientoDTO.setIplog(tipomovimiento.getIplog());
        return tipomovimientoDTO;
    }

    private Tipomovimiento mapToEntity(final TipomovimientoDTO tipomovimientoDTO,
            final Tipomovimiento tipomovimiento) {
        tipomovimiento.setNombre(tipomovimientoDTO.getNombre());
        tipomovimiento.setDescripcion(tipomovimientoDTO.getDescripcion());
        tipomovimiento.setCodigo(tipomovimientoDTO.getCodigo());
        tipomovimiento.setEstado(tipomovimientoDTO.getEstado());
        tipomovimiento.setIdempresasucursal(tipomovimientoDTO.getIdempresasucursal());
        tipomovimiento.setFecharegistro(OffsetDateTime.parse(tipomovimientoDTO.getFecharegistro().toString()));
        tipomovimiento.setFechamodificacion(OffsetDateTime.parse(tipomovimientoDTO.getFechamodificacion().toString()));
        tipomovimiento.setIdusuariocrea(tipomovimientoDTO.getIdusuariocrea());
        tipomovimiento.setIdusuariomodifica(tipomovimientoDTO.getIdusuariomodifica());
        tipomovimiento.setIplog(tipomovimientoDTO.getIplog());
        return tipomovimiento;
    }

}
