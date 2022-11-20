package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Detalleorden;
import com.digitalsystemfroup.tipti.domain.Movimientobodegaitem;
import com.digitalsystemfroup.tipti.domain.Saldobodegaitem;
import com.digitalsystemfroup.tipti.domain.Tipomovimiento;
import com.digitalsystemfroup.tipti.model.MovimientobodegaitemDTO;
import com.digitalsystemfroup.tipti.repos.DetalleordenRepository;
import com.digitalsystemfroup.tipti.repos.MovimientobodegaitemRepository;
import com.digitalsystemfroup.tipti.repos.SaldobodegaitemRepository;
import com.digitalsystemfroup.tipti.repos.TipomovimientoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class MovimientobodegaitemService {

    private final MovimientobodegaitemRepository movimientobodegaitemRepository;
    private final DetalleordenRepository detalleordenRepository;
    private final SaldobodegaitemRepository saldobodegaitemRepository;
    private final TipomovimientoRepository tipomovimientoRepository;

    public MovimientobodegaitemService(
            final MovimientobodegaitemRepository movimientobodegaitemRepository,
            final DetalleordenRepository detalleordenRepository,
            final SaldobodegaitemRepository saldobodegaitemRepository,
            final TipomovimientoRepository tipomovimientoRepository) {
        this.movimientobodegaitemRepository = movimientobodegaitemRepository;
        this.detalleordenRepository = detalleordenRepository;
        this.saldobodegaitemRepository = saldobodegaitemRepository;
        this.tipomovimientoRepository = tipomovimientoRepository;
    }

    public List<MovimientobodegaitemDTO> findAll() {
        return movimientobodegaitemRepository.findAll(Sort.by("idmovimientobodegaitem"))
                .stream()
                .map(movimientobodegaitem -> mapToDTO(movimientobodegaitem, new MovimientobodegaitemDTO()))
                .collect(Collectors.toList());
    }

    public MovimientobodegaitemDTO get(final Long idmovimientobodegaitem) {
        return movimientobodegaitemRepository.findById(idmovimientobodegaitem)
                .map(movimientobodegaitem -> mapToDTO(movimientobodegaitem, new MovimientobodegaitemDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final MovimientobodegaitemDTO movimientobodegaitemDTO) {
        final Movimientobodegaitem movimientobodegaitem = new Movimientobodegaitem();
        mapToEntity(movimientobodegaitemDTO, movimientobodegaitem);
        return movimientobodegaitemRepository.save(movimientobodegaitem).getIdmovimientobodegaitem();
    }

    public void update(final Long idmovimientobodegaitem,
            final MovimientobodegaitemDTO movimientobodegaitemDTO) {
        final Movimientobodegaitem movimientobodegaitem = movimientobodegaitemRepository.findById(idmovimientobodegaitem)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(movimientobodegaitemDTO, movimientobodegaitem);
        movimientobodegaitemRepository.save(movimientobodegaitem);
    }

    public void delete(final Long idmovimientobodegaitem) {
        movimientobodegaitemRepository.deleteById(idmovimientobodegaitem);
    }

    private MovimientobodegaitemDTO mapToDTO(final Movimientobodegaitem movimientobodegaitem,
            final MovimientobodegaitemDTO movimientobodegaitemDTO) {
        movimientobodegaitemDTO.setIdmovimientobodegaitem(movimientobodegaitem.getIdmovimientobodegaitem());
        movimientobodegaitemDTO.setDescripciontipomovimiento(movimientobodegaitem.getDescripciontipomovimiento());
        movimientobodegaitemDTO.setDescripcion(movimientobodegaitem.getDescripcion());
        movimientobodegaitemDTO.setCantidad(movimientobodegaitem.getCantidad());
        movimientobodegaitemDTO.setSaldo(movimientobodegaitem.getSaldo());
        movimientobodegaitemDTO.setPreciounitario(movimientobodegaitem.getPreciounitario());
        movimientobodegaitemDTO.setPreciocosto(movimientobodegaitem.getPreciocosto());
        movimientobodegaitemDTO.setPrecioinventario(movimientobodegaitem.getPrecioinventario());
        movimientobodegaitemDTO.setTotal(movimientobodegaitem.getTotal());
        movimientobodegaitemDTO.setEstado(movimientobodegaitem.getEstado());
        movimientobodegaitemDTO.setIdempresasucursal(movimientobodegaitem.getIdempresasucursal());
        movimientobodegaitemDTO.setFecharegistro(movimientobodegaitem.getFecharegistro().toString());
        movimientobodegaitemDTO.setFechamodificacion(movimientobodegaitem.getFechamodificacion().toString());
        movimientobodegaitemDTO.setIdusuariocrea(movimientobodegaitem.getIdusuariocrea());
        movimientobodegaitemDTO.setIdusuariomodifica(movimientobodegaitem.getIdusuariomodifica());
        movimientobodegaitemDTO.setIplog(movimientobodegaitem.getIplog());
        movimientobodegaitemDTO.setIddetalleorden(movimientobodegaitem.getIddetalleorden() == null ? null : movimientobodegaitem.getIddetalleorden().getIddetalleorden());
        movimientobodegaitemDTO.setIdsaldobodegaitem(movimientobodegaitem.getIdsaldobodegaitem() == null ? null : movimientobodegaitem.getIdsaldobodegaitem().getIdsaldobodegaitem());
        movimientobodegaitemDTO.setIdtipomovimiento(movimientobodegaitem.getIdtipomovimiento() == null ? null : movimientobodegaitem.getIdtipomovimiento().getIdtipomovimiento());
        return movimientobodegaitemDTO;
    }

    private Movimientobodegaitem mapToEntity(final MovimientobodegaitemDTO movimientobodegaitemDTO,
            final Movimientobodegaitem movimientobodegaitem) {
        movimientobodegaitem.setDescripciontipomovimiento(movimientobodegaitemDTO.getDescripciontipomovimiento());
        movimientobodegaitem.setDescripcion(movimientobodegaitemDTO.getDescripcion());
        movimientobodegaitem.setCantidad(movimientobodegaitemDTO.getCantidad());
        movimientobodegaitem.setSaldo(movimientobodegaitemDTO.getSaldo());
        movimientobodegaitem.setPreciounitario(movimientobodegaitemDTO.getPreciounitario());
        movimientobodegaitem.setPreciocosto(movimientobodegaitemDTO.getPreciocosto());
        movimientobodegaitem.setPrecioinventario(movimientobodegaitemDTO.getPrecioinventario());
        movimientobodegaitem.setTotal(movimientobodegaitemDTO.getTotal());
        movimientobodegaitem.setEstado(movimientobodegaitemDTO.getEstado());
        movimientobodegaitem.setIdempresasucursal(movimientobodegaitemDTO.getIdempresasucursal());
        movimientobodegaitem.setFecharegistro(OffsetDateTime.parse(movimientobodegaitemDTO.getFecharegistro().toString()));
        movimientobodegaitem.setFechamodificacion(OffsetDateTime.parse(movimientobodegaitemDTO.getFechamodificacion().toString()));
        movimientobodegaitem.setIdusuariocrea(movimientobodegaitemDTO.getIdusuariocrea());
        movimientobodegaitem.setIdusuariomodifica(movimientobodegaitemDTO.getIdusuariomodifica());
        movimientobodegaitem.setIplog(movimientobodegaitemDTO.getIplog());
        final Detalleorden iddetalleorden = movimientobodegaitemDTO.getIddetalleorden() == null ? null : detalleordenRepository.findById(movimientobodegaitemDTO.getIddetalleorden())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iddetalleorden not found"));
        movimientobodegaitem.setIddetalleorden(iddetalleorden);
        final Saldobodegaitem idsaldobodegaitem = movimientobodegaitemDTO.getIdsaldobodegaitem() == null ? null : saldobodegaitemRepository.findById(movimientobodegaitemDTO.getIdsaldobodegaitem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idsaldobodegaitem not found"));
        movimientobodegaitem.setIdsaldobodegaitem(idsaldobodegaitem);
        final Tipomovimiento idtipomovimiento = movimientobodegaitemDTO.getIdtipomovimiento() == null ? null : tipomovimientoRepository.findById(movimientobodegaitemDTO.getIdtipomovimiento())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtipomovimiento not found"));
        movimientobodegaitem.setIdtipomovimiento(idtipomovimiento);
        return movimientobodegaitem;
    }

}
