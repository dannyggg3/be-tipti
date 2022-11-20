package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Tipoproducto;
import com.digitalsystemfroup.tipti.model.TipoproductoDTO;
import com.digitalsystemfroup.tipti.repos.TipoproductoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class TipoproductoService {

    private final TipoproductoRepository tipoproductoRepository;

    public TipoproductoService(final TipoproductoRepository tipoproductoRepository) {
        this.tipoproductoRepository = tipoproductoRepository;
    }

    public List<TipoproductoDTO> findAll() {
        return tipoproductoRepository.findAll(Sort.by("idtipoproducto"))
                .stream()
                .map(tipoproducto -> mapToDTO(tipoproducto, new TipoproductoDTO()))
                .collect(Collectors.toList());
    }

    public TipoproductoDTO get(final Long idtipoproducto) {
        return tipoproductoRepository.findById(idtipoproducto)
                .map(tipoproducto -> mapToDTO(tipoproducto, new TipoproductoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final TipoproductoDTO tipoproductoDTO) {
        final Tipoproducto tipoproducto = new Tipoproducto();
        mapToEntity(tipoproductoDTO, tipoproducto);
        return tipoproductoRepository.save(tipoproducto).getIdtipoproducto();
    }

    public void update(final Long idtipoproducto, final TipoproductoDTO tipoproductoDTO) {
        final Tipoproducto tipoproducto = tipoproductoRepository.findById(idtipoproducto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(tipoproductoDTO, tipoproducto);
        tipoproductoRepository.save(tipoproducto);
    }

    public void delete(final Long idtipoproducto) {
        tipoproductoRepository.deleteById(idtipoproducto);
    }

    private TipoproductoDTO mapToDTO(final Tipoproducto tipoproducto,
            final TipoproductoDTO tipoproductoDTO) {
        tipoproductoDTO.setIdtipoproducto(tipoproducto.getIdtipoproducto());
        tipoproductoDTO.setCodigo(tipoproducto.getCodigo());
        tipoproductoDTO.setNombre(tipoproducto.getNombre());
        tipoproductoDTO.setDescripcion(tipoproducto.getDescripcion());
        tipoproductoDTO.setEstado(tipoproducto.getEstado());
        tipoproductoDTO.setIdempresasucursal(tipoproducto.getIdempresasucursal());
        tipoproductoDTO.setFechamodificacion(tipoproducto.getFechamodificacion().toString());
        tipoproductoDTO.setFecharegistro(tipoproducto.getFecharegistro().toString());
        tipoproductoDTO.setIdusuariocrea(tipoproducto.getIdusuariocrea());
        tipoproductoDTO.setIdusuariomodifica(tipoproducto.getIdusuariomodifica());
        tipoproductoDTO.setIplog(tipoproducto.getIplog());
        return tipoproductoDTO;
    }

    private Tipoproducto mapToEntity(final TipoproductoDTO tipoproductoDTO,
            final Tipoproducto tipoproducto) {
        tipoproducto.setCodigo(tipoproductoDTO.getCodigo());
        tipoproducto.setNombre(tipoproductoDTO.getNombre());
        tipoproducto.setDescripcion(tipoproductoDTO.getDescripcion());
        tipoproducto.setEstado(tipoproductoDTO.getEstado());
        tipoproducto.setIdempresasucursal(tipoproductoDTO.getIdempresasucursal());
        tipoproducto.setFechamodificacion(OffsetDateTime.parse(tipoproductoDTO.getFechamodificacion().toString()));
        tipoproducto.setFecharegistro(OffsetDateTime.parse(tipoproductoDTO.getFecharegistro().toString()));
        tipoproducto.setIdusuariocrea(tipoproductoDTO.getIdusuariocrea());
        tipoproducto.setIdusuariomodifica(tipoproductoDTO.getIdusuariomodifica());
        tipoproducto.setIplog(tipoproductoDTO.getIplog());
        return tipoproducto;
    }

}
