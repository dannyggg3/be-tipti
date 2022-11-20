package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Rol;
import com.digitalsystemfroup.tipti.model.RolDTO;
import com.digitalsystemfroup.tipti.repos.RolRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class RolService {

    private final RolRepository rolRepository;

    public RolService(final RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    public List<RolDTO> findAll() {
        return rolRepository.findAll(Sort.by("idrol"))
                .stream()
                .map(rol -> mapToDTO(rol, new RolDTO()))
                .collect(Collectors.toList());
    }

    public RolDTO get(final Long idrol) {
        return rolRepository.findById(idrol)
                .map(rol -> mapToDTO(rol, new RolDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final RolDTO rolDTO) {
        final Rol rol = new Rol();
        mapToEntity(rolDTO, rol);
        return rolRepository.save(rol).getIdrol();
    }

    public void update(final Long idrol, final RolDTO rolDTO) {
        final Rol rol = rolRepository.findById(idrol)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(rolDTO, rol);
        rolRepository.save(rol);
    }

    public void delete(final Long idrol) {
        rolRepository.deleteById(idrol);
    }

    private RolDTO mapToDTO(final Rol rol, final RolDTO rolDTO) {
        rolDTO.setIdrol(rol.getIdrol());
        rolDTO.setNombre(rol.getNombre());
        rolDTO.setAlias(rol.getAlias());
        rolDTO.setEstado(rol.getEstado());
        rolDTO.setIdempresasucursal(rol.getIdempresasucursal());
        rolDTO.setFechamodificacion(rol.getFechamodificacion().toString());
        rolDTO.setFecharegistro(rol.getFecharegistro().toString());
        rolDTO.setIdusuariocrea(rol.getIdusuariocrea());
        rolDTO.setIplog(rol.getIplog());
        rolDTO.setIdusuariomodifica(rol.getIdusuariomodifica());
        return rolDTO;
    }

    private Rol mapToEntity(final RolDTO rolDTO, final Rol rol) {
        rol.setNombre(rolDTO.getNombre());
        rol.setAlias(rolDTO.getAlias());
        rol.setEstado(rolDTO.getEstado());
        rol.setIdempresasucursal(rolDTO.getIdempresasucursal());
        rol.setFechamodificacion(OffsetDateTime.parse(rolDTO.getFechamodificacion().toString()));
        rol.setFecharegistro(OffsetDateTime.parse(rolDTO.getFecharegistro().toString()));
        rol.setIdusuariocrea(rolDTO.getIdusuariocrea());
        rol.setIplog(rolDTO.getIplog());
        rol.setIdusuariomodifica(rolDTO.getIdusuariomodifica());
        return rol;
    }

}
