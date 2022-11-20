package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Catalogo;
import com.digitalsystemfroup.tipti.domain.Tipocatalogo;
import com.digitalsystemfroup.tipti.model.CatalogoDTO;
import com.digitalsystemfroup.tipti.repos.CatalogoRepository;
import com.digitalsystemfroup.tipti.repos.TipocatalogoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CatalogoService {

    private final CatalogoRepository catalogoRepository;
    private final TipocatalogoRepository tipocatalogoRepository;

    public CatalogoService(final CatalogoRepository catalogoRepository,
            final TipocatalogoRepository tipocatalogoRepository) {
        this.catalogoRepository = catalogoRepository;
        this.tipocatalogoRepository = tipocatalogoRepository;
    }

    public List<CatalogoDTO> findAll() {
        return catalogoRepository.findAll(Sort.by("idcatalogo"))
                .stream()
                .map(catalogo -> mapToDTO(catalogo, new CatalogoDTO()))
                .collect(Collectors.toList());
    }

    public CatalogoDTO get(final Long idcatalogo) {
        return catalogoRepository.findById(idcatalogo)
                .map(catalogo -> mapToDTO(catalogo, new CatalogoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final CatalogoDTO catalogoDTO) {
        final Catalogo catalogo = new Catalogo();
        mapToEntity(catalogoDTO, catalogo);
        return catalogoRepository.save(catalogo).getIdcatalogo();
    }

    public void update(final Long idcatalogo, final CatalogoDTO catalogoDTO) {
        final Catalogo catalogo = catalogoRepository.findById(idcatalogo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(catalogoDTO, catalogo);
        catalogoRepository.save(catalogo);
    }

    public void delete(final Long idcatalogo) {
        catalogoRepository.deleteById(idcatalogo);
    }

    private CatalogoDTO mapToDTO(final Catalogo catalogo, final CatalogoDTO catalogoDTO) {
        catalogoDTO.setIdcatalogo(catalogo.getIdcatalogo());
        catalogoDTO.setCodigo(catalogo.getCodigo());
        catalogoDTO.setNombre(catalogo.getNombre());
        catalogoDTO.setDescripcion(catalogo.getDescripcion());
        catalogoDTO.setEstado(catalogo.getEstado());
        catalogoDTO.setIdempresasucursal(catalogo.getIdempresasucursal());
        catalogoDTO.setFecharegistro(catalogo.getFecharegistro().toString());
        catalogoDTO.setFechamodificacion(catalogo.getFechamodificacion().toString());
        catalogoDTO.setIdusuariocrea(catalogo.getIdusuariocrea());
        catalogoDTO.setIdusuariomodifica(catalogo.getIdusuariomodifica());
        catalogoDTO.setIplog(catalogo.getIplog());
        catalogoDTO.setIdtipocatalogo(catalogo.getIdtipocatalogo() == null ? null : catalogo.getIdtipocatalogo().getIdtipocatalogo());
        return catalogoDTO;
    }

    private Catalogo mapToEntity(final CatalogoDTO catalogoDTO, final Catalogo catalogo) {
        catalogo.setCodigo(catalogoDTO.getCodigo());
        catalogo.setNombre(catalogoDTO.getNombre());
        catalogo.setDescripcion(catalogoDTO.getDescripcion());
        catalogo.setEstado(catalogoDTO.getEstado());
        catalogo.setIdempresasucursal(catalogoDTO.getIdempresasucursal());
        catalogo.setFecharegistro(OffsetDateTime.parse(catalogoDTO.getFecharegistro().toString()));
        catalogo.setFechamodificacion(OffsetDateTime.parse(catalogoDTO.getFechamodificacion().toString()));
        catalogo.setIdusuariocrea(catalogoDTO.getIdusuariocrea());
        catalogo.setIdusuariomodifica(catalogoDTO.getIdusuariomodifica());
        catalogo.setIplog(catalogoDTO.getIplog());
        final Tipocatalogo idtipocatalogo = catalogoDTO.getIdtipocatalogo() == null ? null : tipocatalogoRepository.findById(catalogoDTO.getIdtipocatalogo())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtipocatalogo not found"));
        catalogo.setIdtipocatalogo(idtipocatalogo);
        return catalogo;
    }

}
