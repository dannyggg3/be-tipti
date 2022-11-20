package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Rol;
import com.digitalsystemfroup.tipti.domain.Rolusuario;
import com.digitalsystemfroup.tipti.domain.Usuario;
import com.digitalsystemfroup.tipti.model.RolusuarioDTO;
import com.digitalsystemfroup.tipti.repos.RolRepository;
import com.digitalsystemfroup.tipti.repos.RolusuarioRepository;
import com.digitalsystemfroup.tipti.repos.UsuarioRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class RolusuarioService {

    private final RolusuarioRepository rolusuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;

    public RolusuarioService(final RolusuarioRepository rolusuarioRepository,
            final RolRepository rolRepository, final UsuarioRepository usuarioRepository) {
        this.rolusuarioRepository = rolusuarioRepository;
        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<RolusuarioDTO> findAll() {
        return rolusuarioRepository.findAll(Sort.by("idrolusuario"))
                .stream()
                .map(rolusuario -> mapToDTO(rolusuario, new RolusuarioDTO()))
                .collect(Collectors.toList());
    }

    public RolusuarioDTO get(final Long idrolusuario) {
        return rolusuarioRepository.findById(idrolusuario)
                .map(rolusuario -> mapToDTO(rolusuario, new RolusuarioDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final RolusuarioDTO rolusuarioDTO) {
        final Rolusuario rolusuario = new Rolusuario();
        mapToEntity(rolusuarioDTO, rolusuario);
        return rolusuarioRepository.save(rolusuario).getIdrolusuario();
    }

    public void update(final Long idrolusuario, final RolusuarioDTO rolusuarioDTO) {
        final Rolusuario rolusuario = rolusuarioRepository.findById(idrolusuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(rolusuarioDTO, rolusuario);
        rolusuarioRepository.save(rolusuario);
    }

    public void delete(final Long idrolusuario) {
        rolusuarioRepository.deleteById(idrolusuario);
    }

    private RolusuarioDTO mapToDTO(final Rolusuario rolusuario, final RolusuarioDTO rolusuarioDTO) {
        rolusuarioDTO.setIdrolusuario(rolusuario.getIdrolusuario());
        rolusuarioDTO.setNombre(rolusuario.getNombre());
        rolusuarioDTO.setDescripcion(rolusuario.getDescripcion());
        rolusuarioDTO.setEstado(rolusuario.getEstado());
        rolusuarioDTO.setIdempresasucursal(rolusuario.getIdempresasucursal());
        rolusuarioDTO.setFecharegistro(rolusuario.getFecharegistro().toString());
        rolusuarioDTO.setFechamodificacion(rolusuario.getFechamodificacion().toString());
        rolusuarioDTO.setIdusuariocrea(rolusuario.getIdusuariocrea());
        rolusuarioDTO.setIdusuariomodifica(rolusuario.getIdusuariomodifica());
        rolusuarioDTO.setIplog(rolusuario.getIplog());
        rolusuarioDTO.setIdrol(rolusuario.getIdrol() == null ? null : rolusuario.getIdrol().getIdrol());
        rolusuarioDTO.setIdusuario(rolusuario.getIdusuario() == null ? null : rolusuario.getIdusuario().getIdusuario());
        return rolusuarioDTO;
    }

    private Rolusuario mapToEntity(final RolusuarioDTO rolusuarioDTO, final Rolusuario rolusuario) {
        rolusuario.setNombre(rolusuarioDTO.getNombre());
        rolusuario.setDescripcion(rolusuarioDTO.getDescripcion());
        rolusuario.setEstado(rolusuarioDTO.getEstado());
        rolusuario.setIdempresasucursal(rolusuarioDTO.getIdempresasucursal());
        rolusuario.setFecharegistro(OffsetDateTime.parse(rolusuarioDTO.getFecharegistro().toString()));
        rolusuario.setFechamodificacion(OffsetDateTime.parse(rolusuarioDTO.getFechamodificacion().toString()));
        rolusuario.setIdusuariocrea(rolusuarioDTO.getIdusuariocrea());
        rolusuario.setIdusuariomodifica(rolusuarioDTO.getIdusuariomodifica());
        rolusuario.setIplog(rolusuarioDTO.getIplog());
        final Rol idrol = rolusuarioDTO.getIdrol() == null ? null : rolRepository.findById(rolusuarioDTO.getIdrol())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idrol not found"));
        rolusuario.setIdrol(idrol);
        final Usuario idusuario = rolusuarioDTO.getIdusuario() == null ? null : usuarioRepository.findById(rolusuarioDTO.getIdusuario())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idusuario not found"));
        rolusuario.setIdusuario(idusuario);
        return rolusuario;
    }

}
