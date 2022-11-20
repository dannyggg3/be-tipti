package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Canton;
import com.digitalsystemfroup.tipti.domain.Provincia;
import com.digitalsystemfroup.tipti.model.CantonDTO;
import com.digitalsystemfroup.tipti.repos.CantonRepository;
import com.digitalsystemfroup.tipti.repos.ProvinciaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CantonService {

    private final CantonRepository cantonRepository;
    private final ProvinciaRepository provinciaRepository;

    public CantonService(final CantonRepository cantonRepository,
            final ProvinciaRepository provinciaRepository) {
        this.cantonRepository = cantonRepository;
        this.provinciaRepository = provinciaRepository;
    }

    public List<CantonDTO> findAll() {
        return cantonRepository.findAll(Sort.by("idcanton"))
                .stream()
                .map(canton -> mapToDTO(canton, new CantonDTO()))
                .collect(Collectors.toList());
    }

    public CantonDTO get(final Long idcanton) {
        return cantonRepository.findById(idcanton)
                .map(canton -> mapToDTO(canton, new CantonDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final CantonDTO cantonDTO) {
        final Canton canton = new Canton();
        mapToEntity(cantonDTO, canton);
        return cantonRepository.save(canton).getIdcanton();
    }

    public void update(final Long idcanton, final CantonDTO cantonDTO) {
        final Canton canton = cantonRepository.findById(idcanton)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(cantonDTO, canton);
        cantonRepository.save(canton);
    }

    public void delete(final Long idcanton) {
        cantonRepository.deleteById(idcanton);
    }

    private CantonDTO mapToDTO(final Canton canton, final CantonDTO cantonDTO) {
        cantonDTO.setIdcanton(canton.getIdcanton());
        cantonDTO.setCodigo(canton.getCodigo());
        cantonDTO.setNombre(canton.getNombre());
        cantonDTO.setCodigozip(canton.getCodigozip());
        cantonDTO.setEstado(canton.getEstado());
        cantonDTO.setIdempresasucursal(canton.getIdempresasucursal());
        cantonDTO.setFecharegistro(canton.getFecharegistro().toString());
        cantonDTO.setFechamodificacion(canton.getFechamodificacion().toString());
        cantonDTO.setIdusuariocrea(canton.getIdusuariocrea());
        cantonDTO.setIdusuariomodifica(canton.getIdusuariomodifica());
        cantonDTO.setIplog(canton.getIplog());
        cantonDTO.setIdprovincia(canton.getIdprovincia() == null ? null : canton.getIdprovincia().getIdprovincia());
        return cantonDTO;
    }

    private Canton mapToEntity(final CantonDTO cantonDTO, final Canton canton) {
        canton.setCodigo(cantonDTO.getCodigo());
        canton.setNombre(cantonDTO.getNombre());
        canton.setCodigozip(cantonDTO.getCodigozip());
        canton.setEstado(cantonDTO.getEstado());
        canton.setIdempresasucursal(cantonDTO.getIdempresasucursal());
        canton.setFecharegistro(OffsetDateTime.parse(cantonDTO.getFecharegistro().toString()));
        canton.setFechamodificacion(OffsetDateTime.parse(cantonDTO.getFechamodificacion().toString()));
        canton.setIdusuariocrea(cantonDTO.getIdusuariocrea());
        canton.setIdusuariomodifica(cantonDTO.getIdusuariomodifica());
        canton.setIplog(cantonDTO.getIplog());
        final Provincia idprovincia = cantonDTO.getIdprovincia() == null ? null : provinciaRepository.findById(cantonDTO.getIdprovincia())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idprovincia not found"));
        canton.setIdprovincia(idprovincia);
        return canton;
    }

}
