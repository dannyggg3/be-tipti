package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Caracteristicaitem;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Tipocatalogo;
import com.digitalsystemfroup.tipti.model.CaracteristicaitemDTO;
import com.digitalsystemfroup.tipti.repos.CaracteristicaitemRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;
import com.digitalsystemfroup.tipti.repos.TipocatalogoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CaracteristicaitemService {

    private final CaracteristicaitemRepository caracteristicaitemRepository;
    private final ItemRepository itemRepository;
    private final TipocatalogoRepository tipocatalogoRepository;

    public CaracteristicaitemService(
            final CaracteristicaitemRepository caracteristicaitemRepository,
            final ItemRepository itemRepository,
            final TipocatalogoRepository tipocatalogoRepository) {
        this.caracteristicaitemRepository = caracteristicaitemRepository;
        this.itemRepository = itemRepository;
        this.tipocatalogoRepository = tipocatalogoRepository;
    }

    public List<CaracteristicaitemDTO> findAll() {
        return caracteristicaitemRepository.findAll(Sort.by("idcaracteristicaitem"))
                .stream()
                .map(caracteristicaitem -> mapToDTO(caracteristicaitem, new CaracteristicaitemDTO()))
                .collect(Collectors.toList());
    }

    public CaracteristicaitemDTO get(final Long idcaracteristicaitem) {
        return caracteristicaitemRepository.findById(idcaracteristicaitem)
                .map(caracteristicaitem -> mapToDTO(caracteristicaitem, new CaracteristicaitemDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final CaracteristicaitemDTO caracteristicaitemDTO) {
        final Caracteristicaitem caracteristicaitem = new Caracteristicaitem();
        mapToEntity(caracteristicaitemDTO, caracteristicaitem);
        return caracteristicaitemRepository.save(caracteristicaitem).getIdcaracteristicaitem();
    }

    public void update(final Long idcaracteristicaitem,
            final CaracteristicaitemDTO caracteristicaitemDTO) {
        final Caracteristicaitem caracteristicaitem = caracteristicaitemRepository.findById(idcaracteristicaitem)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(caracteristicaitemDTO, caracteristicaitem);
        caracteristicaitemRepository.save(caracteristicaitem);
    }

    public void delete(final Long idcaracteristicaitem) {
        caracteristicaitemRepository.deleteById(idcaracteristicaitem);
    }

    private CaracteristicaitemDTO mapToDTO(final Caracteristicaitem caracteristicaitem,
            final CaracteristicaitemDTO caracteristicaitemDTO) {
        caracteristicaitemDTO.setIdcaracteristicaitem(caracteristicaitem.getIdcaracteristicaitem());
        caracteristicaitemDTO.setIdcatalogo(caracteristicaitem.getIdcatalogo());
        caracteristicaitemDTO.setValor(caracteristicaitem.getValor());
        caracteristicaitemDTO.setEstado(caracteristicaitem.getEstado());
        caracteristicaitemDTO.setIdempresasucursal(caracteristicaitem.getIdempresasucursal());
        caracteristicaitemDTO.setFecharegistro(caracteristicaitem.getFecharegistro().toString());
        caracteristicaitemDTO.setFechamodificacion(caracteristicaitem.getFechamodificacion().toString());
        caracteristicaitemDTO.setIdusuariocrea(caracteristicaitem.getIdusuariocrea());
        caracteristicaitemDTO.setIdusuariomodifica(caracteristicaitem.getIdusuariomodifica());
        caracteristicaitemDTO.setIplog(caracteristicaitem.getIplog());
        caracteristicaitemDTO.setIditem(caracteristicaitem.getIditem() == null ? null : caracteristicaitem.getIditem().getIditem());
        caracteristicaitemDTO.setIdtipocatalogo(caracteristicaitem.getIdtipocatalogo() == null ? null : caracteristicaitem.getIdtipocatalogo().getIdtipocatalogo());
        return caracteristicaitemDTO;
    }

    private Caracteristicaitem mapToEntity(final CaracteristicaitemDTO caracteristicaitemDTO,
            final Caracteristicaitem caracteristicaitem) {
        caracteristicaitem.setIdcatalogo(caracteristicaitemDTO.getIdcatalogo());
        caracteristicaitem.setValor(caracteristicaitemDTO.getValor());
        caracteristicaitem.setEstado(caracteristicaitemDTO.getEstado());
        caracteristicaitem.setIdempresasucursal(caracteristicaitemDTO.getIdempresasucursal());
        caracteristicaitem.setFecharegistro(OffsetDateTime.parse(caracteristicaitemDTO.getFecharegistro().toString()));
        caracteristicaitem.setFechamodificacion(OffsetDateTime.parse(caracteristicaitemDTO.getFechamodificacion().toString()));
        caracteristicaitem.setIdusuariocrea(caracteristicaitemDTO.getIdusuariocrea());
        caracteristicaitem.setIdusuariomodifica(caracteristicaitemDTO.getIdusuariomodifica());
        caracteristicaitem.setIplog(caracteristicaitemDTO.getIplog());
        final Item iditem = caracteristicaitemDTO.getIditem() == null ? null : itemRepository.findById(caracteristicaitemDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        caracteristicaitem.setIditem(iditem);
        final Tipocatalogo idtipocatalogo = caracteristicaitemDTO.getIdtipocatalogo() == null ? null : tipocatalogoRepository.findById(caracteristicaitemDTO.getIdtipocatalogo())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtipocatalogo not found"));
        caracteristicaitem.setIdtipocatalogo(idtipocatalogo);
        return caracteristicaitem;
    }

}
