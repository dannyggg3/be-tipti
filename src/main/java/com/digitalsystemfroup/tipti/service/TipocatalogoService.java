package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Tipocatalogo;
import com.digitalsystemfroup.tipti.model.TipocatalogoDTO;
import com.digitalsystemfroup.tipti.repos.TipocatalogoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class TipocatalogoService {

    private final TipocatalogoRepository tipocatalogoRepository;

    public TipocatalogoService(final TipocatalogoRepository tipocatalogoRepository) {
        this.tipocatalogoRepository = tipocatalogoRepository;
    }

    public List<TipocatalogoDTO> findAll() {
        return tipocatalogoRepository.findAll(Sort.by("idtipocatalogo"))
                .stream()
                .map(tipocatalogo -> mapToDTO(tipocatalogo, new TipocatalogoDTO()))
                .collect(Collectors.toList());
    }

    public TipocatalogoDTO get(final Long idtipocatalogo) {
        return tipocatalogoRepository.findById(idtipocatalogo)
                .map(tipocatalogo -> mapToDTO(tipocatalogo, new TipocatalogoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final TipocatalogoDTO tipocatalogoDTO) {
        final Tipocatalogo tipocatalogo = new Tipocatalogo();
        mapToEntity(tipocatalogoDTO, tipocatalogo);
        return tipocatalogoRepository.save(tipocatalogo).getIdtipocatalogo();
    }

    public void update(final Long idtipocatalogo, final TipocatalogoDTO tipocatalogoDTO) {
        final Tipocatalogo tipocatalogo = tipocatalogoRepository.findById(idtipocatalogo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(tipocatalogoDTO, tipocatalogo);
        tipocatalogoRepository.save(tipocatalogo);
    }

    public void delete(final Long idtipocatalogo) {
        tipocatalogoRepository.deleteById(idtipocatalogo);
    }

    private TipocatalogoDTO mapToDTO(final Tipocatalogo tipocatalogo,
            final TipocatalogoDTO tipocatalogoDTO) {
        tipocatalogoDTO.setIdtipocatalogo(tipocatalogo.getIdtipocatalogo());
        tipocatalogoDTO.setCodigo(tipocatalogo.getCodigo());
        tipocatalogoDTO.setNombre(tipocatalogo.getNombre());
        tipocatalogoDTO.setDescripcion(tipocatalogo.getDescripcion());
        tipocatalogoDTO.setSeleccionable(tipocatalogo.getSeleccionable());
        tipocatalogoDTO.setEstado(tipocatalogo.getEstado());
        tipocatalogoDTO.setIdempresasucursal(tipocatalogo.getIdempresasucursal());
        tipocatalogoDTO.setFecharegistro(tipocatalogo.getFecharegistro().toString());
        tipocatalogoDTO.setFechamodificacion(tipocatalogo.getFechamodificacion().toString());
        tipocatalogoDTO.setIdusuariocrea(tipocatalogo.getIdusuariocrea());
        tipocatalogoDTO.setIdusuariomodifica(tipocatalogo.getIdusuariomodifica());
        tipocatalogoDTO.setIplog(tipocatalogo.getIplog());
        return tipocatalogoDTO;
    }

    private Tipocatalogo mapToEntity(final TipocatalogoDTO tipocatalogoDTO,
            final Tipocatalogo tipocatalogo) {
        tipocatalogo.setCodigo(tipocatalogoDTO.getCodigo());
        tipocatalogo.setNombre(tipocatalogoDTO.getNombre());
        tipocatalogo.setDescripcion(tipocatalogoDTO.getDescripcion());
        tipocatalogo.setSeleccionable(tipocatalogoDTO.getSeleccionable());
        tipocatalogo.setEstado(tipocatalogoDTO.getEstado());
        tipocatalogo.setIdempresasucursal(tipocatalogoDTO.getIdempresasucursal());
        tipocatalogo.setFecharegistro(OffsetDateTime.parse(tipocatalogoDTO.getFecharegistro().toString()));
        tipocatalogo.setFechamodificacion(OffsetDateTime.parse(tipocatalogoDTO.getFechamodificacion().toString()));
        tipocatalogo.setIdusuariocrea(tipocatalogoDTO.getIdusuariocrea());
        tipocatalogo.setIdusuariomodifica(tipocatalogoDTO.getIdusuariomodifica());
        tipocatalogo.setIplog(tipocatalogoDTO.getIplog());
        return tipocatalogo;
    }

}
