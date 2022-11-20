package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Marca;
import com.digitalsystemfroup.tipti.domain.Modelo;
import com.digitalsystemfroup.tipti.model.ModeloDTO;
import com.digitalsystemfroup.tipti.repos.MarcaRepository;
import com.digitalsystemfroup.tipti.repos.ModeloRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ModeloService {

    private final ModeloRepository modeloRepository;
    private final MarcaRepository marcaRepository;

    public ModeloService(final ModeloRepository modeloRepository,
            final MarcaRepository marcaRepository) {
        this.modeloRepository = modeloRepository;
        this.marcaRepository = marcaRepository;
    }

    public List<ModeloDTO> findAll() {
        return modeloRepository.findAll(Sort.by("idmodelo"))
                .stream()
                .map(modelo -> mapToDTO(modelo, new ModeloDTO()))
                .collect(Collectors.toList());
    }

    public ModeloDTO get(final Long idmodelo) {
        return modeloRepository.findById(idmodelo)
                .map(modelo -> mapToDTO(modelo, new ModeloDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ModeloDTO modeloDTO) {
        final Modelo modelo = new Modelo();
        mapToEntity(modeloDTO, modelo);
        return modeloRepository.save(modelo).getIdmodelo();
    }

    public void update(final Long idmodelo, final ModeloDTO modeloDTO) {
        final Modelo modelo = modeloRepository.findById(idmodelo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(modeloDTO, modelo);
        modeloRepository.save(modelo);
    }

    public void delete(final Long idmodelo) {
        modeloRepository.deleteById(idmodelo);
    }

    private ModeloDTO mapToDTO(final Modelo modelo, final ModeloDTO modeloDTO) {
        modeloDTO.setIdmodelo(modelo.getIdmodelo());
        modeloDTO.setCodigo(modelo.getCodigo());
        modeloDTO.setNombre(modelo.getNombre());
        modeloDTO.setDescripcion(modelo.getDescripcion());
        modeloDTO.setEstado(modelo.getEstado());
        modeloDTO.setIdempresasucursal(modelo.getIdempresasucursal());
        modeloDTO.setFecharegistro(modelo.getFecharegistro().toString());
        modeloDTO.setFechamodificacion(modelo.getFechamodificacion().toString());
        modeloDTO.setIdusuariocrea(modelo.getIdusuariocrea());
        modeloDTO.setIdusuariomodifica(modelo.getIdusuariomodifica());
        modeloDTO.setIplog(modelo.getIplog());
        modeloDTO.setIdmarca(modelo.getIdmarca() == null ? null : modelo.getIdmarca().getIdmarca());
        return modeloDTO;
    }

    private Modelo mapToEntity(final ModeloDTO modeloDTO, final Modelo modelo) {
        modelo.setCodigo(modeloDTO.getCodigo());
        modelo.setNombre(modeloDTO.getNombre());
        modelo.setDescripcion(modeloDTO.getDescripcion());
        modelo.setEstado(modeloDTO.getEstado());
        modelo.setIdempresasucursal(modeloDTO.getIdempresasucursal());
        modelo.setFecharegistro(OffsetDateTime.parse(modeloDTO.getFecharegistro().toString()));
        modelo.setFechamodificacion(OffsetDateTime.parse(modeloDTO.getFechamodificacion().toString()));
        modelo.setIdusuariocrea(modeloDTO.getIdusuariocrea());
        modelo.setIdusuariomodifica(modeloDTO.getIdusuariomodifica());
        modelo.setIplog(modeloDTO.getIplog());
        final Marca idmarca = modeloDTO.getIdmarca() == null ? null : marcaRepository.findById(modeloDTO.getIdmarca())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idmarca not found"));
        modelo.setIdmarca(idmarca);
        return modelo;
    }

}
