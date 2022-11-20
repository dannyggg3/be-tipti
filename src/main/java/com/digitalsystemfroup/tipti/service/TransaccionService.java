package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Modulo;
import com.digitalsystemfroup.tipti.domain.Transaccion;
import com.digitalsystemfroup.tipti.model.TransaccionDTO;
import com.digitalsystemfroup.tipti.repos.ModuloRepository;
import com.digitalsystemfroup.tipti.repos.TransaccionRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private final ModuloRepository moduloRepository;

    public TransaccionService(final TransaccionRepository transaccionRepository,
            final ModuloRepository moduloRepository) {
        this.transaccionRepository = transaccionRepository;
        this.moduloRepository = moduloRepository;
    }

    public List<TransaccionDTO> findAll() {
        return transaccionRepository.findAll(Sort.by("idtransaccion"))
                .stream()
                .map(transaccion -> mapToDTO(transaccion, new TransaccionDTO()))
                .collect(Collectors.toList());
    }

    public TransaccionDTO get(final Long idtransaccion) {
        return transaccionRepository.findById(idtransaccion)
                .map(transaccion -> mapToDTO(transaccion, new TransaccionDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final TransaccionDTO transaccionDTO) {
        final Transaccion transaccion = new Transaccion();
        mapToEntity(transaccionDTO, transaccion);
        return transaccionRepository.save(transaccion).getIdtransaccion();
    }

    public void update(final Long idtransaccion, final TransaccionDTO transaccionDTO) {
        final Transaccion transaccion = transaccionRepository.findById(idtransaccion)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(transaccionDTO, transaccion);
        transaccionRepository.save(transaccion);
    }

    public void delete(final Long idtransaccion) {
        transaccionRepository.deleteById(idtransaccion);
    }

    private TransaccionDTO mapToDTO(final Transaccion transaccion,
            final TransaccionDTO transaccionDTO) {
        transaccionDTO.setIdtransaccion(transaccion.getIdtransaccion());
        transaccionDTO.setNombre(transaccion.getNombre());
        transaccionDTO.setDescripcion(transaccion.getDescripcion());
        transaccionDTO.setPagina(transaccion.getPagina());
        transaccionDTO.setOrden(transaccion.getOrden());
        transaccionDTO.setNivel(transaccion.getNivel());
        transaccionDTO.setIcono(transaccion.getIcono());
        transaccionDTO.setEstado(transaccion.getEstado());
        transaccionDTO.setIdempresasucursal(transaccion.getIdempresasucursal());
        transaccionDTO.setFechamodificacion(transaccion.getFechamodificacion().toString());
        transaccionDTO.setFecharegistro(transaccion.getFecharegistro().toString());
        transaccionDTO.setIdusuariocrea(transaccion.getIdusuariocrea());
        transaccionDTO.setIplog(transaccion.getIplog());
        transaccionDTO.setIdusuariomodifica(transaccion.getIdusuariomodifica());
        transaccionDTO.setIdmodulo(transaccion.getIdmodulo() == null ? null : transaccion.getIdmodulo().getIdmodulo());
        transaccionDTO.setIdtransaccionPadre(transaccion.getIdtransaccionPadre() == null ? null : transaccion.getIdtransaccionPadre().getIdtransaccion());
        return transaccionDTO;
    }

    private Transaccion mapToEntity(final TransaccionDTO transaccionDTO,
            final Transaccion transaccion) {
        transaccion.setNombre(transaccionDTO.getNombre());
        transaccion.setDescripcion(transaccionDTO.getDescripcion());
        transaccion.setPagina(transaccionDTO.getPagina());
        transaccion.setOrden(transaccionDTO.getOrden());
        transaccion.setNivel(transaccionDTO.getNivel());
        transaccion.setIcono(transaccionDTO.getIcono());
        transaccion.setEstado(transaccionDTO.getEstado());
        transaccion.setIdempresasucursal(transaccionDTO.getIdempresasucursal());
        transaccion.setFechamodificacion(OffsetDateTime.parse(transaccionDTO.getFechamodificacion().toString()));
        transaccion.setFecharegistro(OffsetDateTime.parse(transaccionDTO.getFecharegistro().toString()));
        transaccion.setIdusuariocrea(transaccionDTO.getIdusuariocrea());
        transaccion.setIplog(transaccionDTO.getIplog());
        transaccion.setIdusuariomodifica(transaccionDTO.getIdusuariomodifica());
        final Modulo idmodulo = transaccionDTO.getIdmodulo() == null ? null : moduloRepository.findById(transaccionDTO.getIdmodulo())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idmodulo not found"));
        transaccion.setIdmodulo(idmodulo);
        final Transaccion idtransaccionPadre = transaccionDTO.getIdtransaccionPadre() == null ? null : transaccionRepository.findById(transaccionDTO.getIdtransaccionPadre())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtransaccionPadre not found"));
        transaccion.setIdtransaccionPadre(idtransaccionPadre);
        return transaccion;
    }

}
