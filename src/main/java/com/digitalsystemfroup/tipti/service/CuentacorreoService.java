package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Cuentacorreo;
import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.model.CuentacorreoDTO;
import com.digitalsystemfroup.tipti.repos.CuentacorreoRepository;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CuentacorreoService {

    private final CuentacorreoRepository cuentacorreoRepository;
    private final EmpresaRepository empresaRepository;

    public CuentacorreoService(final CuentacorreoRepository cuentacorreoRepository,
            final EmpresaRepository empresaRepository) {
        this.cuentacorreoRepository = cuentacorreoRepository;
        this.empresaRepository = empresaRepository;
    }

    public List<CuentacorreoDTO> findAll() {
        return cuentacorreoRepository.findAll(Sort.by("idcuentacorreo"))
                .stream()
                .map(cuentacorreo -> mapToDTO(cuentacorreo, new CuentacorreoDTO()))
                .collect(Collectors.toList());
    }

    public CuentacorreoDTO get(final Long idcuentacorreo) {
        return cuentacorreoRepository.findById(idcuentacorreo)
                .map(cuentacorreo -> mapToDTO(cuentacorreo, new CuentacorreoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final CuentacorreoDTO cuentacorreoDTO) {
        final Cuentacorreo cuentacorreo = new Cuentacorreo();
        mapToEntity(cuentacorreoDTO, cuentacorreo);
        return cuentacorreoRepository.save(cuentacorreo).getIdcuentacorreo();
    }

    public void update(final Long idcuentacorreo, final CuentacorreoDTO cuentacorreoDTO) {
        final Cuentacorreo cuentacorreo = cuentacorreoRepository.findById(idcuentacorreo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(cuentacorreoDTO, cuentacorreo);
        cuentacorreoRepository.save(cuentacorreo);
    }

    public void delete(final Long idcuentacorreo) {
        cuentacorreoRepository.deleteById(idcuentacorreo);
    }

    private CuentacorreoDTO mapToDTO(final Cuentacorreo cuentacorreo,
            final CuentacorreoDTO cuentacorreoDTO) {
        cuentacorreoDTO.setIdcuentacorreo(cuentacorreo.getIdcuentacorreo());
        cuentacorreoDTO.setTiponotificacion(cuentacorreo.getTiponotificacion());
        cuentacorreoDTO.setHost(cuentacorreo.getHost());
        cuentacorreoDTO.setTls(cuentacorreo.getTls());
        cuentacorreoDTO.setPuerto(cuentacorreo.getPuerto());
        cuentacorreoDTO.setMailer(cuentacorreo.getMailer());
        cuentacorreoDTO.setCorreoemisor(cuentacorreo.getCorreoemisor());
        cuentacorreoDTO.setAliascorreoemisor(cuentacorreo.getAliascorreoemisor());
        cuentacorreoDTO.setClavecorreoemisor(cuentacorreo.getClavecorreoemisor());
        cuentacorreoDTO.setEstado(cuentacorreo.getEstado());
        cuentacorreoDTO.setFecharegistro(cuentacorreo.getFecharegistro().toString());
        cuentacorreoDTO.setFechamodificacion(cuentacorreo.getFechamodificacion().toString());
        cuentacorreoDTO.setIdusuariocrea(cuentacorreo.getIdusuariocrea());
        cuentacorreoDTO.setIdusuariomodifica(cuentacorreo.getIdusuariomodifica());
        cuentacorreoDTO.setIplog(cuentacorreo.getIplog());
        cuentacorreoDTO.setTimeout(cuentacorreo.getTimeout());
        cuentacorreoDTO.setIdempresasucursal(cuentacorreo.getIdempresasucursal());
        cuentacorreoDTO.setIdempresa(cuentacorreo.getIdempresa() == null ? null : cuentacorreo.getIdempresa().getIdempresa());
        return cuentacorreoDTO;
    }

    private Cuentacorreo mapToEntity(final CuentacorreoDTO cuentacorreoDTO,
            final Cuentacorreo cuentacorreo) {
        cuentacorreo.setTiponotificacion(cuentacorreoDTO.getTiponotificacion());
        cuentacorreo.setHost(cuentacorreoDTO.getHost());
        cuentacorreo.setTls(cuentacorreoDTO.getTls());
        cuentacorreo.setPuerto(cuentacorreoDTO.getPuerto());
        cuentacorreo.setMailer(cuentacorreoDTO.getMailer());
        cuentacorreo.setCorreoemisor(cuentacorreoDTO.getCorreoemisor());
        cuentacorreo.setAliascorreoemisor(cuentacorreoDTO.getAliascorreoemisor());
        cuentacorreo.setClavecorreoemisor(cuentacorreoDTO.getClavecorreoemisor());
        cuentacorreo.setEstado(cuentacorreoDTO.getEstado());
        cuentacorreo.setFecharegistro(OffsetDateTime.parse(cuentacorreoDTO.getFecharegistro().toString()));
        cuentacorreo.setFechamodificacion(OffsetDateTime.parse(cuentacorreoDTO.getFechamodificacion().toString()));
        cuentacorreo.setIdusuariocrea(cuentacorreoDTO.getIdusuariocrea());
        cuentacorreo.setIdusuariomodifica(cuentacorreoDTO.getIdusuariomodifica());
        cuentacorreo.setIplog(cuentacorreoDTO.getIplog());
        cuentacorreo.setTimeout(cuentacorreoDTO.getTimeout());
        cuentacorreo.setIdempresasucursal(cuentacorreoDTO.getIdempresasucursal());
        final Empresa idempresa = cuentacorreoDTO.getIdempresa() == null ? null : empresaRepository.findById(cuentacorreoDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        cuentacorreo.setIdempresa(idempresa);
        return cuentacorreo;
    }

}
