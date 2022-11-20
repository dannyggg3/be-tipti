package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Empresasucursal;
import com.digitalsystemfroup.tipti.model.EmpresasucursalDTO;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.EmpresasucursalRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class EmpresasucursalService {

    private final EmpresasucursalRepository empresasucursalRepository;
    private final EmpresaRepository empresaRepository;

    public EmpresasucursalService(final EmpresasucursalRepository empresasucursalRepository,
            final EmpresaRepository empresaRepository) {
        this.empresasucursalRepository = empresasucursalRepository;
        this.empresaRepository = empresaRepository;
    }

    public List<EmpresasucursalDTO> findAll() {
        return empresasucursalRepository.findAll(Sort.by("idempresasucursal"))
                .stream()
                .map(empresasucursal -> mapToDTO(empresasucursal, new EmpresasucursalDTO()))
                .collect(Collectors.toList());
    }

    public EmpresasucursalDTO get(final Long idempresasucursal) {
        return empresasucursalRepository.findById(idempresasucursal)
                .map(empresasucursal -> mapToDTO(empresasucursal, new EmpresasucursalDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final EmpresasucursalDTO empresasucursalDTO) {
        final Empresasucursal empresasucursal = new Empresasucursal();
        mapToEntity(empresasucursalDTO, empresasucursal);
        return empresasucursalRepository.save(empresasucursal).getIdempresasucursal();
    }

    public void update(final Long idempresasucursal, final EmpresasucursalDTO empresasucursalDTO) {
        final Empresasucursal empresasucursal = empresasucursalRepository.findById(idempresasucursal)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(empresasucursalDTO, empresasucursal);
        empresasucursalRepository.save(empresasucursal);
    }

    public void delete(final Long idempresasucursal) {
        empresasucursalRepository.deleteById(idempresasucursal);
    }

    private EmpresasucursalDTO mapToDTO(final Empresasucursal empresasucursal,
            final EmpresasucursalDTO empresasucursalDTO) {
        empresasucursalDTO.setIdempresasucursal(empresasucursal.getIdempresasucursal());
        empresasucursalDTO.setTipo(empresasucursal.getTipo());
        empresasucursalDTO.setNombresucursal(empresasucursal.getNombresucursal());
        empresasucursalDTO.setDireccionsucursal(empresasucursal.getDireccionsucursal());
        empresasucursalDTO.setContacto(empresasucursal.getContacto());
        empresasucursalDTO.setTelefono(empresasucursal.getTelefono());
        empresasucursalDTO.setEmail(empresasucursal.getEmail());
        empresasucursalDTO.setEstado(empresasucursal.getEstado());
        empresasucursalDTO.setFecharegistro(empresasucursal.getFecharegistro().toString());
        empresasucursalDTO.setFechamodificacion(empresasucursal.getFechamodificacion().toString());
        empresasucursalDTO.setIdusuariocrea(empresasucursal.getIdusuariocrea());
        empresasucursalDTO.setIdusuariomodifica(empresasucursal.getIdusuariomodifica());
        empresasucursalDTO.setIplog(empresasucursal.getIplog());
        empresasucursalDTO.setIdempresa(empresasucursal.getIdempresa() == null ? null : empresasucursal.getIdempresa().getIdempresa());
        return empresasucursalDTO;
    }

    private Empresasucursal mapToEntity(final EmpresasucursalDTO empresasucursalDTO,
            final Empresasucursal empresasucursal) {
        empresasucursal.setTipo(empresasucursalDTO.getTipo());
        empresasucursal.setNombresucursal(empresasucursalDTO.getNombresucursal());
        empresasucursal.setDireccionsucursal(empresasucursalDTO.getDireccionsucursal());
        empresasucursal.setContacto(empresasucursalDTO.getContacto());
        empresasucursal.setTelefono(empresasucursalDTO.getTelefono());
        empresasucursal.setEmail(empresasucursalDTO.getEmail());
        empresasucursal.setEstado(empresasucursalDTO.getEstado());
        empresasucursal.setFecharegistro(OffsetDateTime.parse(empresasucursalDTO.getFecharegistro().toString()));
        empresasucursal.setFechamodificacion(OffsetDateTime.parse(empresasucursalDTO.getFechamodificacion().toString()));
        empresasucursal.setIdusuariocrea(empresasucursalDTO.getIdusuariocrea());
        empresasucursal.setIdusuariomodifica(empresasucursalDTO.getIdusuariomodifica());
        empresasucursal.setIplog(empresasucursalDTO.getIplog());
        final Empresa idempresa = empresasucursalDTO.getIdempresa() == null ? null : empresaRepository.findById(empresasucursalDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        empresasucursal.setIdempresa(idempresa);
        return empresasucursal;
    }

}
