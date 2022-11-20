package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Pais;
import com.digitalsystemfroup.tipti.model.PaisDTO;
import com.digitalsystemfroup.tipti.repos.PaisRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService(final PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public List<PaisDTO> findAll() {
        return paisRepository.findAll(Sort.by("idpais"))
                .stream()
                .map(pais -> mapToDTO(pais, new PaisDTO()))
                .collect(Collectors.toList());
    }

    public PaisDTO get(final Long idpais) {
        return paisRepository.findById(idpais)
                .map(pais -> mapToDTO(pais, new PaisDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final PaisDTO paisDTO) {
        final Pais pais = new Pais();
        mapToEntity(paisDTO, pais);
        return paisRepository.save(pais).getIdpais();
    }

    public void update(final Long idpais, final PaisDTO paisDTO) {
        final Pais pais = paisRepository.findById(idpais)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(paisDTO, pais);
        paisRepository.save(pais);
    }

    public void delete(final Long idpais) {
        paisRepository.deleteById(idpais);
    }

    private PaisDTO mapToDTO(final Pais pais, final PaisDTO paisDTO) {
        paisDTO.setIdpais(pais.getIdpais());
        paisDTO.setCodigoant(pais.getCodigoant());
        paisDTO.setNombre(pais.getNombre());
        paisDTO.setCodigoint(pais.getCodigoint());
        paisDTO.setAlias(pais.getAlias());
        paisDTO.setIdempresasucursal(pais.getIdempresasucursal());
        paisDTO.setFechamodificacion(pais.getFechamodificacion().toString());
        paisDTO.setFecharegistro(pais.getFecharegistro().toString());
        paisDTO.setIdusuariolog(pais.getIdusuariolog());
        paisDTO.setIplog(pais.getIplog());
        paisDTO.setNacionalidad(pais.getNacionalidad());
        paisDTO.setCapital(pais.getCapital());
        paisDTO.setNivel(pais.getNivel());
        return paisDTO;
    }

    private Pais mapToEntity(final PaisDTO paisDTO, final Pais pais) {
        pais.setCodigoant(paisDTO.getCodigoant());
        pais.setNombre(paisDTO.getNombre());
        pais.setCodigoint(paisDTO.getCodigoint());
        pais.setAlias(paisDTO.getAlias());
        pais.setIdempresasucursal(paisDTO.getIdempresasucursal());
        pais.setFechamodificacion(OffsetDateTime.parse(paisDTO.getFechamodificacion().toString()));
        pais.setFecharegistro(OffsetDateTime.parse(paisDTO.getFecharegistro().toString()));
        pais.setIdusuariolog(paisDTO.getIdusuariolog());
        pais.setIplog(paisDTO.getIplog());
        pais.setNacionalidad(paisDTO.getNacionalidad());
        pais.setCapital(paisDTO.getCapital());
        pais.setNivel(paisDTO.getNivel());
        return pais;
    }

}
