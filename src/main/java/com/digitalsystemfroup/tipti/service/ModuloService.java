package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Modulo;
import com.digitalsystemfroup.tipti.domain.Sistema;
import com.digitalsystemfroup.tipti.model.ModuloDTO;
import com.digitalsystemfroup.tipti.repos.ModuloRepository;
import com.digitalsystemfroup.tipti.repos.SistemaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ModuloService {

    private final ModuloRepository moduloRepository;
    private final SistemaRepository sistemaRepository;

    public ModuloService(final ModuloRepository moduloRepository,
            final SistemaRepository sistemaRepository) {
        this.moduloRepository = moduloRepository;
        this.sistemaRepository = sistemaRepository;
    }

    public List<ModuloDTO> findAll() {
        return moduloRepository.findAll(Sort.by("idmodulo"))
                .stream()
                .map(modulo -> mapToDTO(modulo, new ModuloDTO()))
                .collect(Collectors.toList());
    }

    public ModuloDTO get(final Long idmodulo) {
        return moduloRepository.findById(idmodulo)
                .map(modulo -> mapToDTO(modulo, new ModuloDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ModuloDTO moduloDTO) {
        final Modulo modulo = new Modulo();
        mapToEntity(moduloDTO, modulo);
        return moduloRepository.save(modulo).getIdmodulo();
    }

    public void update(final Long idmodulo, final ModuloDTO moduloDTO) {
        final Modulo modulo = moduloRepository.findById(idmodulo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(moduloDTO, modulo);
        moduloRepository.save(modulo);
    }

    public void delete(final Long idmodulo) {
        moduloRepository.deleteById(idmodulo);
    }

    private ModuloDTO mapToDTO(final Modulo modulo, final ModuloDTO moduloDTO) {
        moduloDTO.setIdmodulo(modulo.getIdmodulo());
        moduloDTO.setNombre(modulo.getNombre());
        moduloDTO.setDescripcion(modulo.getDescripcion());
        moduloDTO.setDirectorio(modulo.getDirectorio());
        moduloDTO.setAlias(modulo.getAlias());
        moduloDTO.setEstado(modulo.getEstado());
        moduloDTO.setIdempresasucursal(modulo.getIdempresasucursal());
        moduloDTO.setFechamodificacion(modulo.getFechamodificacion().toString());
        moduloDTO.setFecharegistro(modulo.getFecharegistro().toString());
        moduloDTO.setIdusuariocrea(modulo.getIdusuariocrea());
        moduloDTO.setIplog(modulo.getIplog());
        moduloDTO.setIdusuariomodifica(modulo.getIdusuariomodifica());
        moduloDTO.setIdsistema(modulo.getIdsistema() == null ? null : modulo.getIdsistema().getIdsistema());
        return moduloDTO;
    }

    private Modulo mapToEntity(final ModuloDTO moduloDTO, final Modulo modulo) {
        modulo.setNombre(moduloDTO.getNombre());
        modulo.setDescripcion(moduloDTO.getDescripcion());
        modulo.setDirectorio(moduloDTO.getDirectorio());
        modulo.setAlias(moduloDTO.getAlias());
        modulo.setEstado(moduloDTO.getEstado());
        modulo.setIdempresasucursal(moduloDTO.getIdempresasucursal());
        modulo.setFechamodificacion(OffsetDateTime.parse(moduloDTO.getFechamodificacion().toString()));
        modulo.setFecharegistro(OffsetDateTime.parse(moduloDTO.getFecharegistro().toString()));
        modulo.setIdusuariocrea(moduloDTO.getIdusuariocrea());
        modulo.setIplog(moduloDTO.getIplog());
        modulo.setIdusuariomodifica(moduloDTO.getIdusuariomodifica());
        final Sistema idsistema = moduloDTO.getIdsistema() == null ? null : sistemaRepository.findById(moduloDTO.getIdsistema())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idsistema not found"));
        modulo.setIdsistema(idsistema);
        return modulo;
    }

}
