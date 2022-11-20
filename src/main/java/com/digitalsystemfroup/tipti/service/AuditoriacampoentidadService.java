package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Auditoriacampoentidad;
import com.digitalsystemfroup.tipti.domain.Auditoriaentidad;
import com.digitalsystemfroup.tipti.model.AuditoriacampoentidadDTO;
import com.digitalsystemfroup.tipti.repos.AuditoriacampoentidadRepository;
import com.digitalsystemfroup.tipti.repos.AuditoriaentidadRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AuditoriacampoentidadService {

    private final AuditoriacampoentidadRepository auditoriacampoentidadRepository;
    private final AuditoriaentidadRepository auditoriaentidadRepository;

    public AuditoriacampoentidadService(
            final AuditoriacampoentidadRepository auditoriacampoentidadRepository,
            final AuditoriaentidadRepository auditoriaentidadRepository) {
        this.auditoriacampoentidadRepository = auditoriacampoentidadRepository;
        this.auditoriaentidadRepository = auditoriaentidadRepository;
    }

    public List<AuditoriacampoentidadDTO> findAll() {
        return auditoriacampoentidadRepository.findAll(Sort.by("idauditoriacampoentidad"))
                .stream()
                .map(auditoriacampoentidad -> mapToDTO(auditoriacampoentidad, new AuditoriacampoentidadDTO()))
                .collect(Collectors.toList());
    }

    public AuditoriacampoentidadDTO get(final Long idauditoriacampoentidad) {
        return auditoriacampoentidadRepository.findById(idauditoriacampoentidad)
                .map(auditoriacampoentidad -> mapToDTO(auditoriacampoentidad, new AuditoriacampoentidadDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final AuditoriacampoentidadDTO auditoriacampoentidadDTO) {
        final Auditoriacampoentidad auditoriacampoentidad = new Auditoriacampoentidad();
        mapToEntity(auditoriacampoentidadDTO, auditoriacampoentidad);
        return auditoriacampoentidadRepository.save(auditoriacampoentidad).getIdauditoriacampoentidad();
    }

    public void update(final Long idauditoriacampoentidad,
            final AuditoriacampoentidadDTO auditoriacampoentidadDTO) {
        final Auditoriacampoentidad auditoriacampoentidad = auditoriacampoentidadRepository.findById(idauditoriacampoentidad)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(auditoriacampoentidadDTO, auditoriacampoentidad);
        auditoriacampoentidadRepository.save(auditoriacampoentidad);
    }

    public void delete(final Long idauditoriacampoentidad) {
        auditoriacampoentidadRepository.deleteById(idauditoriacampoentidad);
    }

    private AuditoriacampoentidadDTO mapToDTO(final Auditoriacampoentidad auditoriacampoentidad,
            final AuditoriacampoentidadDTO auditoriacampoentidadDTO) {
        auditoriacampoentidadDTO.setIdauditoriacampoentidad(auditoriacampoentidad.getIdauditoriacampoentidad());
        auditoriacampoentidadDTO.setNombrecampo(auditoriacampoentidad.getNombrecampo());
        auditoriacampoentidadDTO.setTipodatocampo(auditoriacampoentidad.getTipodatocampo());
        auditoriacampoentidadDTO.setValorcampo(auditoriacampoentidad.getValorcampo());
        auditoriacampoentidadDTO.setIdempresasucursal(auditoriacampoentidad.getIdempresasucursal());
        auditoriacampoentidadDTO.setFecharegistro(auditoriacampoentidad.getFecharegistro().toString());
        auditoriacampoentidadDTO.setIdusuariolog(auditoriacampoentidad.getIdusuariolog());
        auditoriacampoentidadDTO.setIplog(auditoriacampoentidad.getIplog());
        auditoriacampoentidadDTO.setIdauditoriaentidad(auditoriacampoentidad.getIdauditoriaentidad() == null ? null : auditoriacampoentidad.getIdauditoriaentidad().getIdauditoriaentidad());
        return auditoriacampoentidadDTO;
    }

    private Auditoriacampoentidad mapToEntity(
            final AuditoriacampoentidadDTO auditoriacampoentidadDTO,
            final Auditoriacampoentidad auditoriacampoentidad) {
        auditoriacampoentidad.setNombrecampo(auditoriacampoentidadDTO.getNombrecampo());
        auditoriacampoentidad.setTipodatocampo(auditoriacampoentidadDTO.getTipodatocampo());
        auditoriacampoentidad.setValorcampo(auditoriacampoentidadDTO.getValorcampo());
        auditoriacampoentidad.setIdempresasucursal(auditoriacampoentidadDTO.getIdempresasucursal());
        auditoriacampoentidad.setFecharegistro(OffsetDateTime.parse(auditoriacampoentidadDTO.getFecharegistro()));
        auditoriacampoentidad.setIdusuariolog(auditoriacampoentidadDTO.getIdusuariolog());
        auditoriacampoentidad.setIplog(auditoriacampoentidadDTO.getIplog());
        final Auditoriaentidad idauditoriaentidad = auditoriacampoentidadDTO.getIdauditoriaentidad() == null ? null : auditoriaentidadRepository.findById(auditoriacampoentidadDTO.getIdauditoriaentidad())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idauditoriaentidad not found"));
        auditoriacampoentidad.setIdauditoriaentidad(idauditoriaentidad);
        return auditoriacampoentidad;
    }

}
