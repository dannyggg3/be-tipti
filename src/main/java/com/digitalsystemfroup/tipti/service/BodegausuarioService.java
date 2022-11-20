package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Bodega;
import com.digitalsystemfroup.tipti.domain.Bodegausuario;
import com.digitalsystemfroup.tipti.domain.Usuario;
import com.digitalsystemfroup.tipti.model.BodegausuarioDTO;
import com.digitalsystemfroup.tipti.repos.BodegaRepository;
import com.digitalsystemfroup.tipti.repos.BodegausuarioRepository;
import com.digitalsystemfroup.tipti.repos.UsuarioRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class BodegausuarioService {

    private final BodegausuarioRepository bodegausuarioRepository;
    private final BodegaRepository bodegaRepository;
    private final UsuarioRepository usuarioRepository;

    public BodegausuarioService(final BodegausuarioRepository bodegausuarioRepository,
            final BodegaRepository bodegaRepository, final UsuarioRepository usuarioRepository) {
        this.bodegausuarioRepository = bodegausuarioRepository;
        this.bodegaRepository = bodegaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<BodegausuarioDTO> findAll() {
        return bodegausuarioRepository.findAll(Sort.by("idbodegausuario"))
                .stream()
                .map(bodegausuario -> mapToDTO(bodegausuario, new BodegausuarioDTO()))
                .collect(Collectors.toList());
    }

    public BodegausuarioDTO get(final Long idbodegausuario) {
        return bodegausuarioRepository.findById(idbodegausuario)
                .map(bodegausuario -> mapToDTO(bodegausuario, new BodegausuarioDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final BodegausuarioDTO bodegausuarioDTO) {
        final Bodegausuario bodegausuario = new Bodegausuario();
        mapToEntity(bodegausuarioDTO, bodegausuario);
        return bodegausuarioRepository.save(bodegausuario).getIdbodegausuario();
    }

    public void update(final Long idbodegausuario, final BodegausuarioDTO bodegausuarioDTO) {
        final Bodegausuario bodegausuario = bodegausuarioRepository.findById(idbodegausuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(bodegausuarioDTO, bodegausuario);
        bodegausuarioRepository.save(bodegausuario);
    }

    public void delete(final Long idbodegausuario) {
        bodegausuarioRepository.deleteById(idbodegausuario);
    }

    private BodegausuarioDTO mapToDTO(final Bodegausuario bodegausuario,
            final BodegausuarioDTO bodegausuarioDTO) {
        bodegausuarioDTO.setIdbodegausuario(bodegausuario.getIdbodegausuario());
        bodegausuarioDTO.setDescripcion(bodegausuario.getDescripcion());
        bodegausuarioDTO.setEstado(bodegausuario.getEstado());
        bodegausuarioDTO.setIdempresasucursal(bodegausuario.getIdempresasucursal());
        bodegausuarioDTO.setFecharegistro(bodegausuario.getFecharegistro().toString());
        bodegausuarioDTO.setFechamodificacion(bodegausuario.getFechamodificacion().toString());
        bodegausuarioDTO.setIdusuariocrea(bodegausuario.getIdusuariocrea());
        bodegausuarioDTO.setIdusuariomodifica(bodegausuario.getIdusuariomodifica());
        bodegausuarioDTO.setIplog(bodegausuario.getIplog());
        bodegausuarioDTO.setIdbodega(bodegausuario.getIdbodega() == null ? null : bodegausuario.getIdbodega().getIdbodega());
        bodegausuarioDTO.setIdusuario(bodegausuario.getIdusuario() == null ? null : bodegausuario.getIdusuario().getIdusuario());
        return bodegausuarioDTO;
    }

    private Bodegausuario mapToEntity(final BodegausuarioDTO bodegausuarioDTO,
            final Bodegausuario bodegausuario) {
        bodegausuario.setDescripcion(bodegausuarioDTO.getDescripcion());
        bodegausuario.setEstado(bodegausuarioDTO.getEstado());
        bodegausuario.setIdempresasucursal(bodegausuarioDTO.getIdempresasucursal());
        bodegausuario.setFecharegistro(OffsetDateTime.parse(bodegausuarioDTO.getFecharegistro().toString()));
        bodegausuario.setFechamodificacion(OffsetDateTime.parse(bodegausuarioDTO.getFechamodificacion().toString()));
        bodegausuario.setIdusuariocrea(bodegausuarioDTO.getIdusuariocrea());
        bodegausuario.setIdusuariomodifica(bodegausuarioDTO.getIdusuariomodifica());
        bodegausuario.setIplog(bodegausuarioDTO.getIplog());
        final Bodega idbodega = bodegausuarioDTO.getIdbodega() == null ? null : bodegaRepository.findById(bodegausuarioDTO.getIdbodega())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idbodega not found"));
        bodegausuario.setIdbodega(idbodega);
        final Usuario idusuario = bodegausuarioDTO.getIdusuario() == null ? null : usuarioRepository.findById(bodegausuarioDTO.getIdusuario())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idusuario not found"));
        bodegausuario.setIdusuario(idusuario);
        return bodegausuario;
    }

}
