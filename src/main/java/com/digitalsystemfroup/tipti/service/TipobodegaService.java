package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Tipobodega;
import com.digitalsystemfroup.tipti.model.TipobodegaDTO;
import com.digitalsystemfroup.tipti.repos.TipobodegaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class TipobodegaService {

    private final TipobodegaRepository tipobodegaRepository;

    public TipobodegaService(final TipobodegaRepository tipobodegaRepository) {
        this.tipobodegaRepository = tipobodegaRepository;
    }

    public List<TipobodegaDTO> findAll() {
        return tipobodegaRepository.findAll(Sort.by("idtipobodega"))
                .stream()
                .map(tipobodega -> mapToDTO(tipobodega, new TipobodegaDTO()))
                .collect(Collectors.toList());
    }

    public TipobodegaDTO get(final Long idtipobodega) {
        return tipobodegaRepository.findById(idtipobodega)
                .map(tipobodega -> mapToDTO(tipobodega, new TipobodegaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final TipobodegaDTO tipobodegaDTO) {
        final Tipobodega tipobodega = new Tipobodega();
        mapToEntity(tipobodegaDTO, tipobodega);
        return tipobodegaRepository.save(tipobodega).getIdtipobodega();
    }

    public void update(final Long idtipobodega, final TipobodegaDTO tipobodegaDTO) {
        final Tipobodega tipobodega = tipobodegaRepository.findById(idtipobodega)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(tipobodegaDTO, tipobodega);
        tipobodegaRepository.save(tipobodega);
    }

    public void delete(final Long idtipobodega) {
        tipobodegaRepository.deleteById(idtipobodega);
    }

    private TipobodegaDTO mapToDTO(final Tipobodega tipobodega, final TipobodegaDTO tipobodegaDTO) {
        tipobodegaDTO.setIdtipobodega(tipobodega.getIdtipobodega());
        tipobodegaDTO.setNombre(tipobodega.getNombre());
        tipobodegaDTO.setDescripcion(tipobodega.getDescripcion());
        tipobodegaDTO.setCodigo(tipobodega.getCodigo());
        tipobodegaDTO.setEstado(tipobodega.getEstado());
        tipobodegaDTO.setIdempresasucursal(tipobodega.getIdempresasucursal());
        tipobodegaDTO.setFecharegistro(tipobodega.getFecharegistro().toString());
        tipobodegaDTO.setFechamodificacion(tipobodega.getFechamodificacion().toString());
        tipobodegaDTO.setIdusuariocrea(tipobodega.getIdusuariocrea());
        tipobodegaDTO.setIdusuariomodifica(tipobodega.getIdusuariomodifica());
        tipobodegaDTO.setIplog(tipobodega.getIplog());
        return tipobodegaDTO;
    }

    private Tipobodega mapToEntity(final TipobodegaDTO tipobodegaDTO, final Tipobodega tipobodega) {
        tipobodega.setNombre(tipobodegaDTO.getNombre());
        tipobodega.setDescripcion(tipobodegaDTO.getDescripcion());
        tipobodega.setCodigo(tipobodegaDTO.getCodigo());
        tipobodega.setEstado(tipobodegaDTO.getEstado());
        tipobodega.setIdempresasucursal(tipobodegaDTO.getIdempresasucursal());
        tipobodega.setFecharegistro(OffsetDateTime.parse(tipobodegaDTO.getFecharegistro().toString()));
        tipobodega.setFechamodificacion(OffsetDateTime.parse(tipobodegaDTO.getFechamodificacion().toString()));
        tipobodega.setIdusuariocrea(tipobodegaDTO.getIdusuariocrea());
        tipobodega.setIdusuariomodifica(tipobodegaDTO.getIdusuariomodifica());
        tipobodega.setIplog(tipobodegaDTO.getIplog());
        return tipobodega;
    }

}
