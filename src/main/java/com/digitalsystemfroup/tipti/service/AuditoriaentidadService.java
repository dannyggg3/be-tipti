package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Auditoriaentidad;
import com.digitalsystemfroup.tipti.model.AuditoriaentidadDTO;
import com.digitalsystemfroup.tipti.repos.AuditoriaentidadRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AuditoriaentidadService {

    private final AuditoriaentidadRepository auditoriaentidadRepository;

    public AuditoriaentidadService(final AuditoriaentidadRepository auditoriaentidadRepository) {
        this.auditoriaentidadRepository = auditoriaentidadRepository;
    }

    public List<AuditoriaentidadDTO> findAll() {
        return auditoriaentidadRepository.findAll(Sort.by("idauditoriaentidad"))
                .stream()
                .map(auditoriaentidad -> mapToDTO(auditoriaentidad, new AuditoriaentidadDTO()))
                .collect(Collectors.toList());
    }

    public AuditoriaentidadDTO get(final Long idauditoriaentidad) {
        return auditoriaentidadRepository.findById(idauditoriaentidad)
                .map(auditoriaentidad -> mapToDTO(auditoriaentidad, new AuditoriaentidadDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final AuditoriaentidadDTO auditoriaentidadDTO) {
        final Auditoriaentidad auditoriaentidad = new Auditoriaentidad();
        mapToEntity(auditoriaentidadDTO, auditoriaentidad);
        return auditoriaentidadRepository.save(auditoriaentidad).getIdauditoriaentidad();
    }

    public void update(final Long idauditoriaentidad,
            final AuditoriaentidadDTO auditoriaentidadDTO) {
        final Auditoriaentidad auditoriaentidad = auditoriaentidadRepository.findById(idauditoriaentidad)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(auditoriaentidadDTO, auditoriaentidad);
        auditoriaentidadRepository.save(auditoriaentidad);
    }

    public void delete(final Long idauditoriaentidad) {
        auditoriaentidadRepository.deleteById(idauditoriaentidad);
    }

    private AuditoriaentidadDTO mapToDTO(final Auditoriaentidad auditoriaentidad,
            final AuditoriaentidadDTO auditoriaentidadDTO) {
        auditoriaentidadDTO.setIdauditoriaentidad(auditoriaentidad.getIdauditoriaentidad());
        auditoriaentidadDTO.setIdregistro(auditoriaentidad.getIdregistro());
        auditoriaentidadDTO.setEntidad(auditoriaentidad.getEntidad());
        auditoriaentidadDTO.setClase(auditoriaentidad.getClase());
        auditoriaentidadDTO.setEsquema(auditoriaentidad.getEsquema());
        auditoriaentidadDTO.setRazon(auditoriaentidad.getRazon());
        auditoriaentidadDTO.setIdempresasucursal(auditoriaentidad.getIdempresasucursal());
        auditoriaentidadDTO.setFecharegistro(auditoriaentidad.getFecharegistro().toString());
        auditoriaentidadDTO.setIdusuariolog(auditoriaentidad.getIdusuariolog());
        auditoriaentidadDTO.setIplog(auditoriaentidad.getIplog());
        return auditoriaentidadDTO;
    }

    private Auditoriaentidad mapToEntity(final AuditoriaentidadDTO auditoriaentidadDTO,
            final Auditoriaentidad auditoriaentidad) {
        auditoriaentidad.setIdregistro(auditoriaentidadDTO.getIdregistro());
        auditoriaentidad.setEntidad(auditoriaentidadDTO.getEntidad());
        auditoriaentidad.setClase(auditoriaentidadDTO.getClase());
        auditoriaentidad.setEsquema(auditoriaentidadDTO.getEsquema());
        auditoriaentidad.setRazon(auditoriaentidadDTO.getRazon());
        auditoriaentidad.setIdempresasucursal(auditoriaentidadDTO.getIdempresasucursal());
        auditoriaentidad.setFecharegistro(OffsetDateTime.parse(auditoriaentidadDTO.getFecharegistro().toString()));
        auditoriaentidad.setIdusuariolog(auditoriaentidadDTO.getIdusuariolog());
        auditoriaentidad.setIplog(auditoriaentidadDTO.getIplog());
        return auditoriaentidad;
    }

}
