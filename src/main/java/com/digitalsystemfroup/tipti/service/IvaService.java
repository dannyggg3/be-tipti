package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Iva;
import com.digitalsystemfroup.tipti.model.IvaDTO;
import com.digitalsystemfroup.tipti.repos.IvaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class IvaService {

    private final IvaRepository ivaRepository;

    public IvaService(final IvaRepository ivaRepository) {
        this.ivaRepository = ivaRepository;
    }

    public List<IvaDTO> findAll() {
        return ivaRepository.findAll(Sort.by("idiva"))
                .stream()
                .map(iva -> mapToDTO(iva, new IvaDTO()))
                .collect(Collectors.toList());
    }

    public IvaDTO get(final Long idiva) {
        return ivaRepository.findById(idiva)
                .map(iva -> mapToDTO(iva, new IvaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final IvaDTO ivaDTO) {
        final Iva iva = new Iva();
        mapToEntity(ivaDTO, iva);
        return ivaRepository.save(iva).getIdiva();
    }

    public void update(final Long idiva, final IvaDTO ivaDTO) {
        final Iva iva = ivaRepository.findById(idiva)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(ivaDTO, iva);
        ivaRepository.save(iva);
    }

    public void delete(final Long idiva) {
        ivaRepository.deleteById(idiva);
    }

    private IvaDTO mapToDTO(final Iva iva, final IvaDTO ivaDTO) {
        ivaDTO.setIdiva(iva.getIdiva());
        ivaDTO.setTipo(iva.getTipo());
        ivaDTO.setValor(iva.getValor());
        ivaDTO.setDescripcion(iva.getDescripcion());
        ivaDTO.setFechainicio(iva.getFechainicio().toString());
        ivaDTO.setFechafin(iva.getFechafin().toString());
        ivaDTO.setEstado(iva.getEstado());
        ivaDTO.setIdempresasucursal(iva.getIdempresasucursal());
        ivaDTO.setFecharegistro(iva.getFecharegistro().toString());
        ivaDTO.setFechamodificacion(iva.getFechamodificacion().toString());
        ivaDTO.setIdusuariocrea(iva.getIdusuariocrea());
        ivaDTO.setIdusuariomodifica(iva.getIdusuariomodifica());
        ivaDTO.setIplog(iva.getIplog());
        ivaDTO.setIdpais(iva.getIdpais());
        return ivaDTO;
    }

    private Iva mapToEntity(final IvaDTO ivaDTO, final Iva iva) {
        iva.setTipo(ivaDTO.getTipo());
        iva.setValor(ivaDTO.getValor());
        iva.setDescripcion(ivaDTO.getDescripcion());
        iva.setFechainicio(OffsetDateTime.parse(ivaDTO.getFechainicio().toString()));
        iva.setFechafin(OffsetDateTime.parse(ivaDTO.getFechafin().toString()));
        iva.setEstado(ivaDTO.getEstado());
        iva.setIdempresasucursal(ivaDTO.getIdempresasucursal());
        iva.setFecharegistro(OffsetDateTime.parse(ivaDTO.getFecharegistro().toString()));
        iva.setFechamodificacion(OffsetDateTime.parse(ivaDTO.getFechamodificacion().toString()));
        iva.setIdusuariocrea(ivaDTO.getIdusuariocrea());
        iva.setIdusuariomodifica(ivaDTO.getIdusuariomodifica());
        iva.setIplog(ivaDTO.getIplog());
        iva.setIdpais(ivaDTO.getIdpais());
        return iva;
    }

}
