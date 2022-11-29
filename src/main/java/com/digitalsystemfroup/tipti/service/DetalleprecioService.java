package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Detalleprecio;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.model.DetalleprecioDTO;
import com.digitalsystemfroup.tipti.repos.DetalleprecioRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class DetalleprecioService {

    private final DetalleprecioRepository detalleprecioRepository;
    private final ItemRepository itemRepository;

    public DetalleprecioService(final DetalleprecioRepository detalleprecioRepository,
            final ItemRepository itemRepository) {
        this.detalleprecioRepository = detalleprecioRepository;
        this.itemRepository = itemRepository;
    }

    public List<DetalleprecioDTO> findAll() {
        return detalleprecioRepository.findAll(Sort.by("iddetalleprecio"))
                .stream()
                .map(detalleprecio -> mapToDTO(detalleprecio, new DetalleprecioDTO()))
                .collect(Collectors.toList());
    }

    public DetalleprecioDTO get(final Long iddetalleprecio) {
        return detalleprecioRepository.findById(iddetalleprecio)
                .map(detalleprecio -> mapToDTO(detalleprecio, new DetalleprecioDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final DetalleprecioDTO detalleprecioDTO) {
        final Detalleprecio detalleprecio = new Detalleprecio();
        mapToEntity(detalleprecioDTO, detalleprecio);
        return detalleprecioRepository.save(detalleprecio).getIddetalleprecio();
    }

    public void update(final Long iddetalleprecio, final DetalleprecioDTO detalleprecioDTO) {
        final Detalleprecio detalleprecio = detalleprecioRepository.findById(iddetalleprecio)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(detalleprecioDTO, detalleprecio);
        detalleprecioRepository.save(detalleprecio);
    }

    public void delete(final Long iddetalleprecio) {
        detalleprecioRepository.deleteById(iddetalleprecio);
    }

    private DetalleprecioDTO mapToDTO(final Detalleprecio detalleprecio,
            final DetalleprecioDTO detalleprecioDTO) {
        detalleprecioDTO.setIddetalleprecio(detalleprecio.getIddetalleprecio());
        detalleprecioDTO.setPreciocosto(detalleprecio.getPreciocosto());
        detalleprecioDTO.setPrecionoafiliado(detalleprecio.getPrecionoafiliado());
        detalleprecioDTO.setPrecioafiliado(detalleprecio.getPrecioafiliado());
        detalleprecioDTO.setPrecionoafiliadofinal(detalleprecio.getPrecionoafiliadofinal());
        detalleprecioDTO.setPrecioafiliadofinal(detalleprecio.getPrecioafiliadofinal());
        detalleprecioDTO.setPreciopromocion(detalleprecio.getPreciopromocion());
        detalleprecioDTO.setCantidadpormayor(detalleprecio.getCantidadpormayor());
        detalleprecioDTO.setComentario(detalleprecio.getComentario());
        detalleprecioDTO.setFechainicio(detalleprecio.getFechainicio().toString());
        detalleprecioDTO.setFechafin(detalleprecio.getFechafin().toString());
        detalleprecioDTO.setAplicapromocion(detalleprecio.getAplicapromocion());
        detalleprecioDTO.setFechainiciopromocion(detalleprecio.getFechainiciopromocion().toString());
        detalleprecioDTO.setFechafinpromocion(detalleprecio.getFechafinpromocion().toString());
        detalleprecioDTO.setEstado(detalleprecio.getEstado());
        detalleprecioDTO.setIdempresasucursal(detalleprecio.getIdempresasucursal());
        detalleprecioDTO.setFecharegistro(detalleprecio.getFecharegistro().toString());
        detalleprecioDTO.setFechamodificacion(detalleprecio.getFechamodificacion().toString());
        detalleprecioDTO.setIdusuariocrea(detalleprecio.getIdusuariocrea());
        detalleprecioDTO.setIdusuariomodifica(detalleprecio.getIdusuariomodifica());
        detalleprecioDTO.setIplog(detalleprecio.getIplog());
        detalleprecioDTO.setIditem(detalleprecio.getIditem() == null ? null : detalleprecio.getIditem().getIditem());
        return detalleprecioDTO;
    }

    private Detalleprecio mapToEntity(final DetalleprecioDTO detalleprecioDTO,
            final Detalleprecio detalleprecio) {
        detalleprecio.setPreciocosto(detalleprecioDTO.getPreciocosto());
        detalleprecio.setPrecionoafiliado(detalleprecioDTO.getPrecionoafiliado());
        detalleprecio.setPrecioafiliado(detalleprecioDTO.getPrecioafiliado());
        detalleprecio.setPrecionoafiliadofinal(detalleprecioDTO.getPrecionoafiliadofinal());
        detalleprecio.setPrecioafiliadofinal(detalleprecioDTO.getPrecioafiliadofinal());
        detalleprecio.setPreciopromocion(detalleprecioDTO.getPreciopromocion());
        detalleprecio.setCantidadpormayor(detalleprecioDTO.getCantidadpormayor());
        detalleprecio.setComentario(detalleprecioDTO.getComentario().toString());
        detalleprecio.setFechainicio(OffsetDateTime.parse(detalleprecioDTO.getFechainicio().toString()));
        detalleprecio.setFechafin(OffsetDateTime.parse(detalleprecioDTO.getFechafin().toString()));
        detalleprecio.setAplicapromocion(detalleprecioDTO.getAplicapromocion());
        detalleprecio.setFechainiciopromocion(OffsetDateTime.parse(detalleprecioDTO.getFechainiciopromocion().toString()));
        detalleprecio.setFechafinpromocion(OffsetDateTime.parse(detalleprecioDTO.getFechafinpromocion().toString()));
        detalleprecio.setEstado(detalleprecioDTO.getEstado());
        detalleprecio.setIdempresasucursal(detalleprecioDTO.getIdempresasucursal());
        detalleprecio.setFecharegistro(OffsetDateTime.parse(detalleprecioDTO.getFecharegistro().toString()));
        detalleprecio.setFechamodificacion(OffsetDateTime.parse(detalleprecioDTO.getFechamodificacion().toString()));
        detalleprecio.setIdusuariocrea(detalleprecioDTO.getIdusuariocrea());
        detalleprecio.setIdusuariomodifica(detalleprecioDTO.getIdusuariomodifica());
        detalleprecio.setIplog(detalleprecioDTO.getIplog());
        final Item iditem = detalleprecioDTO.getIditem() == null ? null : itemRepository.findById(detalleprecioDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        detalleprecio.setIditem(iditem);
        return detalleprecio;
    }

}
