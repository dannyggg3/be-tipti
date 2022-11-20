package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Categoria;
import com.digitalsystemfroup.tipti.domain.Subcategoria;
import com.digitalsystemfroup.tipti.model.SubcategoriaDTO;
import com.digitalsystemfroup.tipti.repos.CategoriaRepository;
import com.digitalsystemfroup.tipti.repos.SubcategoriaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class SubcategoriaService {

    private final SubcategoriaRepository subcategoriaRepository;
    private final CategoriaRepository categoriaRepository;

    public SubcategoriaService(final SubcategoriaRepository subcategoriaRepository,
            final CategoriaRepository categoriaRepository) {
        this.subcategoriaRepository = subcategoriaRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<SubcategoriaDTO> findAll() {
        return subcategoriaRepository.findAll(Sort.by("idsubcategoria"))
                .stream()
                .map(subcategoria -> mapToDTO(subcategoria, new SubcategoriaDTO()))
                .collect(Collectors.toList());
    }

    public SubcategoriaDTO get(final Long idsubcategoria) {
        return subcategoriaRepository.findById(idsubcategoria)
                .map(subcategoria -> mapToDTO(subcategoria, new SubcategoriaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final SubcategoriaDTO subcategoriaDTO) {
        final Subcategoria subcategoria = new Subcategoria();
        mapToEntity(subcategoriaDTO, subcategoria);
        return subcategoriaRepository.save(subcategoria).getIdsubcategoria();
    }

    public void update(final Long idsubcategoria, final SubcategoriaDTO subcategoriaDTO) {
        final Subcategoria subcategoria = subcategoriaRepository.findById(idsubcategoria)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(subcategoriaDTO, subcategoria);
        subcategoriaRepository.save(subcategoria);
    }

    public void delete(final Long idsubcategoria) {
        subcategoriaRepository.deleteById(idsubcategoria);
    }

    private SubcategoriaDTO mapToDTO(final Subcategoria subcategoria,
            final SubcategoriaDTO subcategoriaDTO) {
        subcategoriaDTO.setIdsubcategoria(subcategoria.getIdsubcategoria());
        subcategoriaDTO.setCodigo(subcategoria.getCodigo());
        subcategoriaDTO.setNombre(subcategoria.getNombre());
        subcategoriaDTO.setDescripcion(subcategoria.getDescripcion());
        subcategoriaDTO.setEstado(subcategoria.getEstado());
        subcategoriaDTO.setIdempresasucursal(subcategoria.getIdempresasucursal());
        subcategoriaDTO.setFecharegistro(subcategoria.getFecharegistro().toString());
        subcategoriaDTO.setFechamodificacion(subcategoria.getFechamodificacion().toString());
        subcategoriaDTO.setIdusuariocrea(subcategoria.getIdusuariocrea());
        subcategoriaDTO.setIdusuariomodifica(subcategoria.getIdusuariomodifica());
        subcategoriaDTO.setIplog(subcategoria.getIplog());
        subcategoriaDTO.setIdcategoria(subcategoria.getIdcategoria() == null ? null : subcategoria.getIdcategoria().getIdcategoria());
        return subcategoriaDTO;
    }

    private Subcategoria mapToEntity(final SubcategoriaDTO subcategoriaDTO,
            final Subcategoria subcategoria) {
        subcategoria.setCodigo(subcategoriaDTO.getCodigo());
        subcategoria.setNombre(subcategoriaDTO.getNombre());
        subcategoria.setDescripcion(subcategoriaDTO.getDescripcion());
        subcategoria.setEstado(subcategoriaDTO.getEstado());
        subcategoria.setIdempresasucursal(subcategoriaDTO.getIdempresasucursal());
        subcategoria.setFecharegistro(OffsetDateTime.parse(subcategoriaDTO.getFecharegistro().toString()));
        subcategoria.setFechamodificacion(OffsetDateTime.parse(subcategoriaDTO.getFechamodificacion().toString()));
        subcategoria.setIdusuariocrea(subcategoriaDTO.getIdusuariocrea());
        subcategoria.setIdusuariomodifica(subcategoriaDTO.getIdusuariomodifica());
        subcategoria.setIplog(subcategoriaDTO.getIplog());
        final Categoria idcategoria = subcategoriaDTO.getIdcategoria() == null ? null : categoriaRepository.findById(subcategoriaDTO.getIdcategoria())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idcategoria not found"));
        subcategoria.setIdcategoria(idcategoria);
        return subcategoria;
    }

}
