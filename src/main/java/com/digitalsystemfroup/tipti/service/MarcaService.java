package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Marca;
import com.digitalsystemfroup.tipti.model.MarcaDTO;
import com.digitalsystemfroup.tipti.repos.MarcaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(final MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public List<MarcaDTO> findAll() {
        return marcaRepository.findAll(Sort.by("idmarca"))
                .stream()
                .map(marca -> mapToDTO(marca, new MarcaDTO()))
                .collect(Collectors.toList());
    }

    public MarcaDTO get(final Long idmarca) {
        return marcaRepository.findById(idmarca)
                .map(marca -> mapToDTO(marca, new MarcaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final MarcaDTO marcaDTO) {
        final Marca marca = new Marca();
        mapToEntity(marcaDTO, marca);
        return marcaRepository.save(marca).getIdmarca();
    }

    public void update(final Long idmarca, final MarcaDTO marcaDTO) {
        final Marca marca = marcaRepository.findById(idmarca)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(marcaDTO, marca);
        marcaRepository.save(marca);
    }

    public void delete(final Long idmarca) {
        marcaRepository.deleteById(idmarca);
    }

    private MarcaDTO mapToDTO(final Marca marca, final MarcaDTO marcaDTO) {
        marcaDTO.setIdmarca(marca.getIdmarca());
        marcaDTO.setCodigo(marca.getCodigo());
        marcaDTO.setNombre(marca.getNombre());
        marcaDTO.setDescripcion(marca.getDescripcion());
        marcaDTO.setEstado(marca.getEstado());
        marcaDTO.setIdempresasucursal(marca.getIdempresasucursal());
        marcaDTO.setFecharegistro(marca.getFecharegistro().toString());
        marcaDTO.setFechamodificacion(marca.getFechamodificacion().toString());
        marcaDTO.setIdusuariocrea(marca.getIdusuariocrea());
        marcaDTO.setIdusuariomodifica(marca.getIdusuariomodifica());
        marcaDTO.setIplog(marca.getIplog());
        return marcaDTO;
    }

    private Marca mapToEntity(final MarcaDTO marcaDTO, final Marca marca) {
        marca.setCodigo(marcaDTO.getCodigo());
        marca.setNombre(marcaDTO.getNombre());
        marca.setDescripcion(marcaDTO.getDescripcion());
        marca.setEstado(marcaDTO.getEstado());
        marca.setIdempresasucursal(marcaDTO.getIdempresasucursal());
        marca.setFecharegistro(OffsetDateTime.parse(marcaDTO.getFecharegistro().toString()));
        marca.setFechamodificacion(OffsetDateTime.parse(marcaDTO.getFechamodificacion().toString()));
        marca.setIdusuariocrea(marcaDTO.getIdusuariocrea());
        marca.setIdusuariomodifica(marcaDTO.getIdusuariomodifica());
        marca.setIplog(marcaDTO.getIplog());
        return marca;
    }

}
