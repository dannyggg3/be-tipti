package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Fotografiaitem;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.model.FotografiaitemDTO;
import com.digitalsystemfroup.tipti.repos.FotografiaitemRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class FotografiaitemService {

    private final FotografiaitemRepository fotografiaitemRepository;
    private final ItemRepository itemRepository;

    public FotografiaitemService(final FotografiaitemRepository fotografiaitemRepository,
            final ItemRepository itemRepository) {
        this.fotografiaitemRepository = fotografiaitemRepository;
        this.itemRepository = itemRepository;
    }

    public List<FotografiaitemDTO> findAll() {
        return fotografiaitemRepository.findAll(Sort.by("idfotografiaitem"))
                .stream()
                .map(fotografiaitem -> mapToDTO(fotografiaitem, new FotografiaitemDTO()))
                .collect(Collectors.toList());
    }

    public FotografiaitemDTO get(final Long idfotografiaitem) {
        return fotografiaitemRepository.findById(idfotografiaitem)
                .map(fotografiaitem -> mapToDTO(fotografiaitem, new FotografiaitemDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final FotografiaitemDTO fotografiaitemDTO) {
        final Fotografiaitem fotografiaitem = new Fotografiaitem();
        mapToEntity(fotografiaitemDTO, fotografiaitem);
        return fotografiaitemRepository.save(fotografiaitem).getIdfotografiaitem();
    }

    public void update(final Long idfotografiaitem, final FotografiaitemDTO fotografiaitemDTO) {
        final Fotografiaitem fotografiaitem = fotografiaitemRepository.findById(idfotografiaitem)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(fotografiaitemDTO, fotografiaitem);
        fotografiaitemRepository.save(fotografiaitem);
    }

    public void delete(final Long idfotografiaitem) {
        fotografiaitemRepository.deleteById(idfotografiaitem);
    }

    private FotografiaitemDTO mapToDTO(final Fotografiaitem fotografiaitem,
            final FotografiaitemDTO fotografiaitemDTO) {
        fotografiaitemDTO.setIdfotografiaitem(fotografiaitem.getIdfotografiaitem());
        fotografiaitemDTO.setIddocumento(fotografiaitem.getIddocumento());
        fotografiaitemDTO.setAnexado(fotografiaitem.getAnexado());
        fotografiaitemDTO.setEstado(fotografiaitem.getEstado());
        fotografiaitemDTO.setIdempresasucursal(fotografiaitem.getIdempresasucursal());
        fotografiaitemDTO.setFecharegistro(fotografiaitem.getFecharegistro().toString());
        fotografiaitemDTO.setFechamodificacion(fotografiaitem.getFechamodificacion().toString());
        fotografiaitemDTO.setIdusuariocrea(fotografiaitem.getIdusuariocrea());
        fotografiaitemDTO.setIdusuariomodifica(fotografiaitem.getIdusuariomodifica());
        fotografiaitemDTO.setIplog(fotografiaitem.getIplog());
        fotografiaitemDTO.setIditem(fotografiaitem.getIditem() == null ? null : fotografiaitem.getIditem().getIditem());
        return fotografiaitemDTO;
    }

    private Fotografiaitem mapToEntity(final FotografiaitemDTO fotografiaitemDTO,
            final Fotografiaitem fotografiaitem) {
        fotografiaitem.setIddocumento(fotografiaitemDTO.getIddocumento());
        fotografiaitem.setAnexado(fotografiaitemDTO.getAnexado());
        fotografiaitem.setEstado(fotografiaitemDTO.getEstado());
        fotografiaitem.setIdempresasucursal(fotografiaitemDTO.getIdempresasucursal());
        fotografiaitem.setFecharegistro(OffsetDateTime.parse(fotografiaitemDTO.getFecharegistro().toString()));
        fotografiaitem.setFechamodificacion(OffsetDateTime.parse(fotografiaitemDTO.getFechamodificacion().toString()));
        fotografiaitem.setIdusuariocrea(fotografiaitemDTO.getIdusuariocrea());
        fotografiaitem.setIdusuariomodifica(fotografiaitemDTO.getIdusuariomodifica());
        fotografiaitem.setIplog(fotografiaitemDTO.getIplog());
        final Item iditem = fotografiaitemDTO.getIditem() == null ? null : itemRepository.findById(fotografiaitemDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        fotografiaitem.setIditem(iditem);
        return fotografiaitem;
    }

}
