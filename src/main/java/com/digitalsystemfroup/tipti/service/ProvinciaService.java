package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Pais;
import com.digitalsystemfroup.tipti.domain.Provincia;
import com.digitalsystemfroup.tipti.model.ProvinciaDTO;
import com.digitalsystemfroup.tipti.repos.PaisRepository;
import com.digitalsystemfroup.tipti.repos.ProvinciaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ProvinciaService {

    private final ProvinciaRepository provinciaRepository;
    private final PaisRepository paisRepository;

    public ProvinciaService(final ProvinciaRepository provinciaRepository,
            final PaisRepository paisRepository) {
        this.provinciaRepository = provinciaRepository;
        this.paisRepository = paisRepository;
    }

    public List<ProvinciaDTO> findAll() {
        return provinciaRepository.findAll(Sort.by("idprovincia"))
                .stream()
                .map(provincia -> mapToDTO(provincia, new ProvinciaDTO()))
                .collect(Collectors.toList());
    }

    public ProvinciaDTO get(final Long idprovincia) {
        return provinciaRepository.findById(idprovincia)
                .map(provincia -> mapToDTO(provincia, new ProvinciaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ProvinciaDTO provinciaDTO) {
        final Provincia provincia = new Provincia();
        mapToEntity(provinciaDTO, provincia);
        return provinciaRepository.save(provincia).getIdprovincia();
    }

    public void update(final Long idprovincia, final ProvinciaDTO provinciaDTO) {
        final Provincia provincia = provinciaRepository.findById(idprovincia)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(provinciaDTO, provincia);
        provinciaRepository.save(provincia);
    }

    public void delete(final Long idprovincia) {
        provinciaRepository.deleteById(idprovincia);
    }

    private ProvinciaDTO mapToDTO(final Provincia provincia, final ProvinciaDTO provinciaDTO) {
        provinciaDTO.setIdprovincia(provincia.getIdprovincia());
        provinciaDTO.setCodigo(provincia.getCodigo());
        provinciaDTO.setNombre(provincia.getNombre());
        provinciaDTO.setCapital(provincia.getCapital());
        provinciaDTO.setEstado(provincia.getEstado());
        provinciaDTO.setIdempresasucursal(provincia.getIdempresasucursal());
        provinciaDTO.setFecharegistro(provincia.getFecharegistro().toString());
        provinciaDTO.setFechamodificacion(provincia.getFechamodificacion().toString());
        provinciaDTO.setIdusuariocrea(provincia.getIdusuariocrea());
        provinciaDTO.setIdusuariomodifica(provincia.getIdusuariomodifica());
        provinciaDTO.setIplog(provincia.getIplog());
        provinciaDTO.setIdpais(provincia.getIdpais() == null ? null : provincia.getIdpais().getIdpais());
        return provinciaDTO;
    }

    private Provincia mapToEntity(final ProvinciaDTO provinciaDTO, final Provincia provincia) {
        provincia.setCodigo(provinciaDTO.getCodigo());
        provincia.setNombre(provinciaDTO.getNombre());
        provincia.setCapital(provinciaDTO.getCapital());
        provincia.setEstado(provinciaDTO.getEstado());
        provincia.setIdempresasucursal(provinciaDTO.getIdempresasucursal());
        provincia.setFecharegistro(OffsetDateTime.parse(provinciaDTO.getFecharegistro().toString()));
        provincia.setFechamodificacion(OffsetDateTime.parse(provinciaDTO.getFechamodificacion().toString()));
        provincia.setIdusuariocrea(provinciaDTO.getIdusuariocrea());
        provincia.setIdusuariomodifica(provinciaDTO.getIdusuariomodifica());
        provincia.setIplog(provinciaDTO.getIplog());
        final Pais idpais = provinciaDTO.getIdpais() == null ? null : paisRepository.findById(provinciaDTO.getIdpais())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idpais not found"));
        provincia.setIdpais(idpais);
        return provincia;
    }

}
