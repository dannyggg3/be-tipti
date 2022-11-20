package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Bodega;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Saldobodegaitem;
import com.digitalsystemfroup.tipti.model.SaldobodegaitemDTO;
import com.digitalsystemfroup.tipti.repos.BodegaRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;
import com.digitalsystemfroup.tipti.repos.SaldobodegaitemRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class SaldobodegaitemService {

    private final SaldobodegaitemRepository saldobodegaitemRepository;
    private final BodegaRepository bodegaRepository;
    private final ItemRepository itemRepository;

    public SaldobodegaitemService(final SaldobodegaitemRepository saldobodegaitemRepository,
            final BodegaRepository bodegaRepository, final ItemRepository itemRepository) {
        this.saldobodegaitemRepository = saldobodegaitemRepository;
        this.bodegaRepository = bodegaRepository;
        this.itemRepository = itemRepository;
    }

    public List<SaldobodegaitemDTO> findAll() {
        return saldobodegaitemRepository.findAll(Sort.by("idsaldobodegaitem"))
                .stream()
                .map(saldobodegaitem -> mapToDTO(saldobodegaitem, new SaldobodegaitemDTO()))
                .collect(Collectors.toList());
    }

    public SaldobodegaitemDTO get(final Long idsaldobodegaitem) {
        return saldobodegaitemRepository.findById(idsaldobodegaitem)
                .map(saldobodegaitem -> mapToDTO(saldobodegaitem, new SaldobodegaitemDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final SaldobodegaitemDTO saldobodegaitemDTO) {
        final Saldobodegaitem saldobodegaitem = new Saldobodegaitem();
        mapToEntity(saldobodegaitemDTO, saldobodegaitem);
        return saldobodegaitemRepository.save(saldobodegaitem).getIdsaldobodegaitem();
    }

    public void update(final Long idsaldobodegaitem, final SaldobodegaitemDTO saldobodegaitemDTO) {
        final Saldobodegaitem saldobodegaitem = saldobodegaitemRepository.findById(idsaldobodegaitem)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(saldobodegaitemDTO, saldobodegaitem);
        saldobodegaitemRepository.save(saldobodegaitem);
    }

    public void delete(final Long idsaldobodegaitem) {
        saldobodegaitemRepository.deleteById(idsaldobodegaitem);
    }

    private SaldobodegaitemDTO mapToDTO(final Saldobodegaitem saldobodegaitem,
            final SaldobodegaitemDTO saldobodegaitemDTO) {
        saldobodegaitemDTO.setIdsaldobodegaitem(saldobodegaitem.getIdsaldobodegaitem());
        saldobodegaitemDTO.setSaldo(saldobodegaitem.getSaldo());
        saldobodegaitemDTO.setSaldominimo(saldobodegaitem.getSaldominimo());
        saldobodegaitemDTO.setMailalerta(saldobodegaitem.getMailalerta());
        saldobodegaitemDTO.setEstado(saldobodegaitem.getEstado());
        saldobodegaitemDTO.setIdempresasucursal(saldobodegaitem.getIdempresasucursal());
        saldobodegaitemDTO.setFecharegistro(saldobodegaitem.getFecharegistro().toString());
        saldobodegaitemDTO.setFechamodificacion(saldobodegaitem.getFechamodificacion().toString());
        saldobodegaitemDTO.setIdusuariocrea(saldobodegaitem.getIdusuariocrea());
        saldobodegaitemDTO.setIdusuariomodifica(saldobodegaitem.getIdusuariomodifica());
        saldobodegaitemDTO.setIplog(saldobodegaitem.getIplog());
        saldobodegaitemDTO.setIdbodega(saldobodegaitem.getIdbodega() == null ? null : saldobodegaitem.getIdbodega().getIdbodega());
        saldobodegaitemDTO.setIditem(saldobodegaitem.getIditem() == null ? null : saldobodegaitem.getIditem().getIditem());
        return saldobodegaitemDTO;
    }

    private Saldobodegaitem mapToEntity(final SaldobodegaitemDTO saldobodegaitemDTO,
            final Saldobodegaitem saldobodegaitem) {
        saldobodegaitem.setSaldo(saldobodegaitemDTO.getSaldo());
        saldobodegaitem.setSaldominimo(saldobodegaitemDTO.getSaldominimo());
        saldobodegaitem.setMailalerta(saldobodegaitemDTO.getMailalerta());
        saldobodegaitem.setEstado(saldobodegaitemDTO.getEstado());
        saldobodegaitem.setIdempresasucursal(saldobodegaitemDTO.getIdempresasucursal());
        saldobodegaitem.setFecharegistro(OffsetDateTime.parse(saldobodegaitemDTO.getFecharegistro().toString()));
        saldobodegaitem.setFechamodificacion(OffsetDateTime.parse(saldobodegaitemDTO.getFechamodificacion().toString()));
        saldobodegaitem.setIdusuariocrea(saldobodegaitemDTO.getIdusuariocrea());
        saldobodegaitem.setIdusuariomodifica(saldobodegaitemDTO.getIdusuariomodifica());
        saldobodegaitem.setIplog(saldobodegaitemDTO.getIplog());
        final Bodega idbodega = saldobodegaitemDTO.getIdbodega() == null ? null : bodegaRepository.findById(saldobodegaitemDTO.getIdbodega())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idbodega not found"));
        saldobodegaitem.setIdbodega(idbodega);
        final Item iditem = saldobodegaitemDTO.getIditem() == null ? null : itemRepository.findById(saldobodegaitemDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        saldobodegaitem.setIditem(iditem);
        return saldobodegaitem;
    }

}
