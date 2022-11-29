package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.model.EmpresaDTO;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public EmpresaService(final EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public List<EmpresaDTO> findAll() {
        return empresaRepository.findAll(Sort.by("idempresa"))
                .stream()
                .map(empresa -> mapToDTO(empresa, new EmpresaDTO()))
                .collect(Collectors.toList());
    }

    public EmpresaDTO get(final Long idempresa) {
        return empresaRepository.findById(idempresa)
                .map(empresa -> mapToDTO(empresa, new EmpresaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final EmpresaDTO empresaDTO) {
        final Empresa empresa = new Empresa();
        mapToEntity(empresaDTO, empresa);
        return empresaRepository.save(empresa).getIdempresa();
    }

    public void update(final Long idempresa, final EmpresaDTO empresaDTO) {
        final Empresa empresa = empresaRepository.findById(idempresa)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(empresaDTO, empresa);
        empresaRepository.save(empresa);
    }

    public void delete(final Long idempresa) {
        empresaRepository.deleteById(idempresa);
    }

    private EmpresaDTO mapToDTO(final Empresa empresa, final EmpresaDTO empresaDTO) {
        empresaDTO.setIdempresa(empresa.getIdempresa());
        empresaDTO.setRuc(empresa.getRuc());
        empresaDTO.setNombrecomercial(empresa.getNombrecomercial());
        empresaDTO.setRazonsocial(empresa.getRazonsocial());
        empresaDTO.setDireccion(empresa.getDireccion());
        empresaDTO.setTelefono(empresa.getTelefono());
        empresaDTO.setCorreoelectronico(empresa.getCorreoelectronico());
        empresaDTO.setNombrecontacto(empresa.getNombrecontacto());
        empresaDTO.setTelefonocontacto(empresa.getTelefonocontacto());
        empresaDTO.setLogo(empresa.getLogo());
        empresaDTO.setPaginaweb(empresa.getPaginaweb());
        empresaDTO.setRutaalmacenamiento(empresa.getRutaalmacenamiento());
        empresaDTO.setPrincipal(empresa.getPrincipal());
        empresaDTO.setEstado(empresa.getEstado());
        empresaDTO.setFecharegistro(empresa.getFecharegistro().toString());
        empresaDTO.setFechamodificacion(empresa.getFechamodificacion().toString());
        empresaDTO.setIdusuariocrea(empresa.getIdusuariocrea());
        empresaDTO.setIdusuariomodifica(empresa.getIdusuariomodifica());
        empresaDTO.setIplog(empresa.getIplog());
        empresaDTO.setAplicaivaferiado(empresa.getAplicaivaferiado());
        empresaDTO.setIdpais(empresa.getIdpais());
        return empresaDTO;
    }

    private Empresa mapToEntity(final EmpresaDTO empresaDTO, final Empresa empresa) {
        empresa.setRuc(empresaDTO.getRuc());
        empresa.setNombrecomercial(empresaDTO.getNombrecomercial());
        empresa.setRazonsocial(empresaDTO.getRazonsocial());
        empresa.setDireccion(empresaDTO.getDireccion());
        empresa.setTelefono(empresaDTO.getTelefono());
        empresa.setCorreoelectronico(empresaDTO.getCorreoelectronico());
        empresa.setNombrecontacto(empresaDTO.getNombrecontacto());
        empresa.setTelefonocontacto(empresaDTO.getTelefonocontacto());
        empresa.setLogo(empresaDTO.getLogo());
        empresa.setPaginaweb(empresaDTO.getPaginaweb());
        empresa.setRutaalmacenamiento(empresaDTO.getRutaalmacenamiento());
        empresa.setPrincipal(empresaDTO.getPrincipal());
        empresa.setEstado(empresaDTO.getEstado());
        empresa.setFecharegistro(OffsetDateTime.parse(empresaDTO.getFecharegistro().toString()));
        empresa.setFechamodificacion(OffsetDateTime.parse(empresaDTO.getFechamodificacion().toString()));
        empresa.setIdusuariocrea(empresaDTO.getIdusuariocrea());
        empresa.setIdusuariomodifica(empresaDTO.getIdusuariomodifica());
        empresa.setIplog(empresaDTO.getIplog());
        empresa.setAplicaivaferiado(empresaDTO.getAplicaivaferiado());
        empresa.setIdpais(empresaDTO.getIdpais());
        return empresa;
    }

}
