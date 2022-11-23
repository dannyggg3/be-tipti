package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Bodega;
import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Empresasucursal;
import com.digitalsystemfroup.tipti.domain.Persona;
import com.digitalsystemfroup.tipti.domain.Tipobodega;
import com.digitalsystemfroup.tipti.model.BodegaDTO;
import com.digitalsystemfroup.tipti.repos.BodegaRepository;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.EmpresasucursalRepository;
import com.digitalsystemfroup.tipti.repos.PersonaRepository;
import com.digitalsystemfroup.tipti.repos.TipobodegaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class BodegaService {

    private final BodegaRepository bodegaRepository;
    private final EmpresaRepository empresaRepository;
    private final EmpresasucursalRepository empresasucursalRepository;
    private final PersonaRepository personaRepository;
    private final TipobodegaRepository tipobodegaRepository;

    public BodegaService(final BodegaRepository bodegaRepository,
            final EmpresaRepository empresaRepository,
            final EmpresasucursalRepository empresasucursalRepository,
            final PersonaRepository personaRepository,
            final TipobodegaRepository tipobodegaRepository) {
        this.bodegaRepository = bodegaRepository;
        this.empresaRepository = empresaRepository;
        this.empresasucursalRepository = empresasucursalRepository;
        this.personaRepository = personaRepository;
        this.tipobodegaRepository = tipobodegaRepository;
    }

    public List<BodegaDTO> findAll() {
        return bodegaRepository.findAll(Sort.by("idbodega"))
                .stream()
                .map(bodega -> mapToDTO(bodega, new BodegaDTO()))
                .collect(Collectors.toList());
    }

    public BodegaDTO get(final Long idbodega) {
        return bodegaRepository.findById(idbodega)
                .map(bodega -> mapToDTO(bodega, new BodegaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final BodegaDTO bodegaDTO) {
        final Bodega bodega = new Bodega();
        mapToEntity(bodegaDTO, bodega);
        return bodegaRepository.save(bodega).getIdbodega();
    }

    public void update(final Long idbodega, final BodegaDTO bodegaDTO) {
        final Bodega bodega = bodegaRepository.findById(idbodega)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(bodegaDTO, bodega);
        bodegaRepository.save(bodega);
    }

    public void delete(final Long idbodega) {
        bodegaRepository.deleteById(idbodega);
    }

    private BodegaDTO mapToDTO(final Bodega bodega, final BodegaDTO bodegaDTO) {
        bodegaDTO.setIdbodega(bodega.getIdbodega());
        bodegaDTO.setIdbodegapadre(bodega.getIdbodegapadre());
        bodegaDTO.setIdsucursal(bodega.getIdsucursal());
        bodegaDTO.setCodigo(bodega.getCodigo());
        bodegaDTO.setNombre(bodega.getNombre());
        bodegaDTO.setDescripcion(bodega.getDescripcion());
        bodegaDTO.setBodegaprincipal(bodega.getBodegaprincipal());
        bodegaDTO.setDireccion(bodega.getDireccion());
        bodegaDTO.setTelefono(bodega.getTelefono());
        bodegaDTO.setUbicaciongeografica(bodega.getUbicaciongeografica());
        bodegaDTO.setEstado(bodega.getEstado());
        bodegaDTO.setFecharegistro(bodega.getFecharegistro().toString());
        bodegaDTO.setFechamodificacion(bodega.getFechamodificacion().toString());
        bodegaDTO.setIdusuariocrea(bodega.getIdusuariocrea());
        bodegaDTO.setIdusuariomodifica(bodega.getIdusuariomodifica());
        bodegaDTO.setIplog(bodega.getIplog());
        bodegaDTO.setIdempresa(bodega.getIdempresa() == null ? null : bodega.getIdempresa().getIdempresa());
        bodegaDTO.setIdempresasucursal(bodega.getIdempresasucursal() == null ? null : bodega.getIdempresasucursal().getIdempresasucursal());
        bodegaDTO.setIdresponsable(bodega.getIdresponsable() == null ? null : bodega.getIdresponsable().getIdpersona());
        bodegaDTO.setIdtipobodega(bodega.getIdtipobodega() == null ? null : bodega.getIdtipobodega().getIdtipobodega());
        return bodegaDTO;
    }

    private Bodega mapToEntity(final BodegaDTO bodegaDTO, final Bodega bodega) {
        bodega.setIdbodegapadre(bodegaDTO.getIdbodegapadre());
        bodega.setIdsucursal(bodegaDTO.getIdsucursal());
        bodega.setCodigo(bodegaDTO.getCodigo());
        bodega.setNombre(bodegaDTO.getNombre());
        bodega.setDescripcion(bodegaDTO.getDescripcion());
        bodega.setBodegaprincipal(bodegaDTO.getBodegaprincipal());
        bodega.setDireccion(bodegaDTO.getDireccion());
        bodega.setTelefono(bodegaDTO.getTelefono());
        bodega.setUbicaciongeografica(bodegaDTO.getUbicaciongeografica());
        bodega.setEstado(bodegaDTO.getEstado());
        bodega.setFecharegistro(OffsetDateTime.parse(bodegaDTO.getFecharegistro().toString()));
        bodega.setFechamodificacion(OffsetDateTime.parse(bodegaDTO.getFechamodificacion().toString()));
        bodega.setIdusuariocrea(bodegaDTO.getIdusuariocrea());
        bodega.setIdusuariomodifica(bodegaDTO.getIdusuariomodifica());
        bodega.setIplog(bodegaDTO.getIplog());
        final Empresa idempresa = bodegaDTO.getIdempresa() == null ? null : empresaRepository.findById(bodegaDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        bodega.setIdempresa(idempresa);
        final Empresasucursal idempresasucursal = bodegaDTO.getIdempresasucursal() == null ? null : empresasucursalRepository.findById(bodegaDTO.getIdempresasucursal())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresasucursal not found"));
        bodega.setIdempresasucursal(idempresasucursal);
        final Persona idresponsable = bodegaDTO.getIdresponsable() == null ? null : personaRepository.findById(bodegaDTO.getIdresponsable())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idresponsable not found"));
        bodega.setIdresponsable(idresponsable);
        final Tipobodega idtipobodega = bodegaDTO.getIdtipobodega() == null ? null : tipobodegaRepository.findById(bodegaDTO.getIdtipobodega())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtipobodega not found"));
        bodega.setIdtipobodega(idtipobodega);
        return bodega;
    }

}
