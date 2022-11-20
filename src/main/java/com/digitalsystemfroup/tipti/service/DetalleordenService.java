package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Detalleorden;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Orden;
import com.digitalsystemfroup.tipti.model.DetalleordenDTO;
import com.digitalsystemfroup.tipti.repos.DetalleordenRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;
import com.digitalsystemfroup.tipti.repos.OrdenRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class DetalleordenService {

    private final DetalleordenRepository detalleordenRepository;
    private final ItemRepository itemRepository;
    private final OrdenRepository ordenRepository;

    public DetalleordenService(final DetalleordenRepository detalleordenRepository,
            final ItemRepository itemRepository, final OrdenRepository ordenRepository) {
        this.detalleordenRepository = detalleordenRepository;
        this.itemRepository = itemRepository;
        this.ordenRepository = ordenRepository;
    }

    public List<DetalleordenDTO> findAll() {
        return detalleordenRepository.findAll(Sort.by("iddetalleorden"))
                .stream()
                .map(detalleorden -> mapToDTO(detalleorden, new DetalleordenDTO()))
                .collect(Collectors.toList());
    }

    public DetalleordenDTO get(final Long iddetalleorden) {
        return detalleordenRepository.findById(iddetalleorden)
                .map(detalleorden -> mapToDTO(detalleorden, new DetalleordenDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final DetalleordenDTO detalleordenDTO) {
        final Detalleorden detalleorden = new Detalleorden();
        mapToEntity(detalleordenDTO, detalleorden);
        return detalleordenRepository.save(detalleorden).getIddetalleorden();
    }

    public void update(final Long iddetalleorden, final DetalleordenDTO detalleordenDTO) {
        final Detalleorden detalleorden = detalleordenRepository.findById(iddetalleorden)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(detalleordenDTO, detalleorden);
        detalleordenRepository.save(detalleorden);
    }

    public void delete(final Long iddetalleorden) {
        detalleordenRepository.deleteById(iddetalleorden);
    }

    private DetalleordenDTO mapToDTO(final Detalleorden detalleorden,
            final DetalleordenDTO detalleordenDTO) {
        detalleordenDTO.setIddetalleorden(detalleorden.getIddetalleorden());
        detalleordenDTO.setDescripcion(detalleorden.getDescripcion());
        detalleordenDTO.setPrecio(detalleorden.getPrecio());
        detalleordenDTO.setDescuento(detalleorden.getDescuento());
        detalleordenDTO.setCantidad(detalleorden.getCantidad());
        detalleordenDTO.setSubtotal(detalleorden.getSubtotal());
        detalleordenDTO.setPorcentajeimpuesto(detalleorden.getPorcentajeimpuesto());
        detalleordenDTO.setImpuesto(detalleorden.getImpuesto());
        detalleordenDTO.setTotal(detalleorden.getTotal());
        detalleordenDTO.setEstado(detalleorden.getEstado());
        detalleordenDTO.setIdempresasucursal(detalleorden.getIdempresasucursal());
        detalleordenDTO.setFecharegistro(detalleorden.getFecharegistro().toString());
        detalleordenDTO.setFechamodificacion(detalleorden.getFechamodificacion().toString());
        detalleordenDTO.setIdusuariocrea(detalleorden.getIdusuariocrea());
        detalleordenDTO.setIdusuariomodifica(detalleorden.getIdusuariomodifica());
        detalleordenDTO.setIplog(detalleorden.getIplog());
        detalleordenDTO.setIditem(detalleorden.getIditem() == null ? null : detalleorden.getIditem().getIditem());
        detalleordenDTO.setIdorden(detalleorden.getIdorden() == null ? null : detalleorden.getIdorden().getIdorden());
        return detalleordenDTO;
    }

    private Detalleorden mapToEntity(final DetalleordenDTO detalleordenDTO,
            final Detalleorden detalleorden) {
        detalleorden.setDescripcion(detalleordenDTO.getDescripcion());
        detalleorden.setPrecio(detalleordenDTO.getPrecio());
        detalleorden.setDescuento(detalleordenDTO.getDescuento());
        detalleorden.setCantidad(detalleordenDTO.getCantidad());
        detalleorden.setSubtotal(detalleordenDTO.getSubtotal());
        detalleorden.setPorcentajeimpuesto(detalleordenDTO.getPorcentajeimpuesto());
        detalleorden.setImpuesto(detalleordenDTO.getImpuesto());
        detalleorden.setTotal(detalleordenDTO.getTotal());
        detalleorden.setEstado(detalleordenDTO.getEstado());
        detalleorden.setIdempresasucursal(detalleordenDTO.getIdempresasucursal());
        detalleorden.setFecharegistro(OffsetDateTime.parse(detalleordenDTO.getFecharegistro().toString()));
        detalleorden.setFechamodificacion(OffsetDateTime.parse(detalleordenDTO.getFechamodificacion().toString()));
        detalleorden.setIdusuariocrea(detalleordenDTO.getIdusuariocrea());
        detalleorden.setIdusuariomodifica(detalleordenDTO.getIdusuariomodifica());
        detalleorden.setIplog(detalleordenDTO.getIplog());
        final Item iditem = detalleordenDTO.getIditem() == null ? null : itemRepository.findById(detalleordenDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        detalleorden.setIditem(iditem);
        final Orden idorden = detalleordenDTO.getIdorden() == null ? null : ordenRepository.findById(detalleordenDTO.getIdorden())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idorden not found"));
        detalleorden.setIdorden(idorden);
        return detalleorden;
    }

}
