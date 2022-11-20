package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Categoria;
import com.digitalsystemfroup.tipti.model.CategoriaDTO;
import com.digitalsystemfroup.tipti.repos.CategoriaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(final CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaDTO> findAll() {
        return categoriaRepository.findAll(Sort.by("idcategoria"))
                .stream()
                .map(categoria -> mapToDTO(categoria, new CategoriaDTO()))
                .collect(Collectors.toList());
    }

    public CategoriaDTO get(final Long idcategoria) {
        return categoriaRepository.findById(idcategoria)
                .map(categoria -> mapToDTO(categoria, new CategoriaDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final CategoriaDTO categoriaDTO) {
        final Categoria categoria = new Categoria();
        mapToEntity(categoriaDTO, categoria);
        return categoriaRepository.save(categoria).getIdcategoria();
    }

    public void update(final Long idcategoria, final CategoriaDTO categoriaDTO) {
        final Categoria categoria = categoriaRepository.findById(idcategoria)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(categoriaDTO, categoria);
        categoriaRepository.save(categoria);
    }

    public void delete(final Long idcategoria) {
        categoriaRepository.deleteById(idcategoria);
    }

    private CategoriaDTO mapToDTO(final Categoria categoria, final CategoriaDTO categoriaDTO) {
        categoriaDTO.setIdcategoria(categoria.getIdcategoria());
        categoriaDTO.setCodigo(categoria.getCodigo());
        categoriaDTO.setNombre(categoria.getNombre());
        categoriaDTO.setDescripcion(categoria.getDescripcion());
        categoriaDTO.setComision(categoria.getComision());
        categoriaDTO.setEstado(categoria.getEstado());
        categoriaDTO.setIdempresasucursal(categoria.getIdempresasucursal());
        categoriaDTO.setFecharegistro(categoria.getFecharegistro().toString());
        categoriaDTO.setFechamodificacion(categoria.getFechamodificacion().toString());
        categoriaDTO.setIdusuariocrea(categoria.getIdusuariocrea());
        categoriaDTO.setIdusuariomodifica(categoria.getIdusuariomodifica());
        categoriaDTO.setIplog(categoria.getIplog());
        return categoriaDTO;
    }

    private Categoria mapToEntity(final CategoriaDTO categoriaDTO, final Categoria categoria) {
        categoria.setCodigo(categoriaDTO.getCodigo());
        categoria.setNombre(categoriaDTO.getNombre());
        categoria.setDescripcion(categoriaDTO.getDescripcion());
        categoria.setComision(categoriaDTO.getComision());
        categoria.setEstado(categoriaDTO.getEstado());
        categoria.setIdempresasucursal(categoriaDTO.getIdempresasucursal());
        categoria.setFecharegistro(OffsetDateTime.parse(categoriaDTO.getFecharegistro().toString()));
        categoria.setFechamodificacion(OffsetDateTime.parse(categoriaDTO.getFechamodificacion().toString()));
        categoria.setIdusuariocrea(categoriaDTO.getIdusuariocrea());
        categoria.setIdusuariomodifica(categoriaDTO.getIdusuariomodifica());
        categoria.setIplog(categoriaDTO.getIplog());
        return categoria;
    }

}
