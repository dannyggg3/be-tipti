package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Categoria;
import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Producto;
import com.digitalsystemfroup.tipti.domain.Tipoproducto;
import com.digitalsystemfroup.tipti.domain.Unidadmedida;
import com.digitalsystemfroup.tipti.model.ProductoDTO;
import com.digitalsystemfroup.tipti.repos.CategoriaRepository;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.ProductoRepository;
import com.digitalsystemfroup.tipti.repos.TipoproductoRepository;
import com.digitalsystemfroup.tipti.repos.UnidadmedidaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final EmpresaRepository empresaRepository;
    private final TipoproductoRepository tipoproductoRepository;
    private final UnidadmedidaRepository unidadmedidaRepository;

    public ProductoService(final ProductoRepository productoRepository,
            final CategoriaRepository categoriaRepository,
            final EmpresaRepository empresaRepository,
            final TipoproductoRepository tipoproductoRepository,
            final UnidadmedidaRepository unidadmedidaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.empresaRepository = empresaRepository;
        this.tipoproductoRepository = tipoproductoRepository;
        this.unidadmedidaRepository = unidadmedidaRepository;
    }

    public List<ProductoDTO> findAll() {
        return productoRepository.findAll(Sort.by("idproducto"))
                .stream()
                .map(producto -> mapToDTO(producto, new ProductoDTO()))
                .collect(Collectors.toList());
    }

    public ProductoDTO get(final Long idproducto) {
        return productoRepository.findById(idproducto)
                .map(producto -> mapToDTO(producto, new ProductoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ProductoDTO productoDTO) {
        final Producto producto = new Producto();
        mapToEntity(productoDTO, producto);
        return productoRepository.save(producto).getIdproducto();
    }

    public void update(final Long idproducto, final ProductoDTO productoDTO) {
        final Producto producto = productoRepository.findById(idproducto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(productoDTO, producto);
        productoRepository.save(producto);
    }

    public void delete(final Long idproducto) {
        productoRepository.deleteById(idproducto);
    }

    private ProductoDTO mapToDTO(final Producto producto, final ProductoDTO productoDTO) {
        productoDTO.setIdproducto(producto.getIdproducto());
        productoDTO.setIdsubcategoria(producto.getIdsubcategoria());
        productoDTO.setCodigo(producto.getCodigo());
        productoDTO.setNombre(producto.getNombre());
        productoDTO.setDescripcion(producto.getDescripcion());
        productoDTO.setSecuencial(producto.getSecuencial());
        productoDTO.setAplicaiva(producto.getAplicaiva());
        productoDTO.setAplicadescuento(producto.getAplicadescuento());
        productoDTO.setEstado(producto.getEstado());
        productoDTO.setIdempresasucursal(producto.getIdempresasucursal());
        productoDTO.setFecharegistro( producto.getFecharegistro().toString());
        productoDTO.setFechamodificacion(producto.getFechamodificacion().toString());
        productoDTO.setIdusuariocrea(producto.getIdusuariocrea());
        productoDTO.setIdusuariomodifica(producto.getIdusuariomodifica());
        productoDTO.setIplog(producto.getIplog());
        productoDTO.setIdcategoria(producto.getIdcategoria() == null ? null : producto.getIdcategoria().getIdcategoria());
        productoDTO.setIdempresa(producto.getIdempresa() == null ? null : producto.getIdempresa().getIdempresa());
        productoDTO.setIdtipoproducto(producto.getIdtipoproducto() == null ? null : producto.getIdtipoproducto().getIdtipoproducto());
        productoDTO.setIdunidadmedida(producto.getIdunidadmedida() == null ? null : producto.getIdunidadmedida().getIdunidadmedida());
        return productoDTO;
    }

    private Producto mapToEntity(final ProductoDTO productoDTO, final Producto producto) {
        producto.setIdsubcategoria(productoDTO.getIdsubcategoria());
        producto.setCodigo(productoDTO.getCodigo());
        producto.setNombre(productoDTO.getNombre());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setSecuencial(productoDTO.getSecuencial());
        producto.setAplicaiva(productoDTO.getAplicaiva());
        producto.setAplicadescuento(productoDTO.getAplicadescuento());
        producto.setEstado(productoDTO.getEstado());
        producto.setIdempresasucursal(productoDTO.getIdempresasucursal());
        producto.setFecharegistro( OffsetDateTime.parse( productoDTO.getFecharegistro()));
        producto.setFechamodificacion( OffsetDateTime.parse( productoDTO.getFechamodificacion()));
        producto.setIdusuariocrea(productoDTO.getIdusuariocrea());
        producto.setIdusuariomodifica(productoDTO.getIdusuariomodifica());
        producto.setIplog(productoDTO.getIplog());
        final Categoria idcategoria = productoDTO.getIdcategoria() == null ? null : categoriaRepository.findById(productoDTO.getIdcategoria())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idcategoria not found"));
        producto.setIdcategoria(idcategoria);
        final Empresa idempresa = productoDTO.getIdempresa() == null ? null : empresaRepository.findById(productoDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        producto.setIdempresa(idempresa);
        final Tipoproducto idtipoproducto = productoDTO.getIdtipoproducto() == null ? null : tipoproductoRepository.findById(productoDTO.getIdtipoproducto())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtipoproducto not found"));
        producto.setIdtipoproducto(idtipoproducto);
        final Unidadmedida idunidadmedida = productoDTO.getIdunidadmedida() == null ? null : unidadmedidaRepository.findById(productoDTO.getIdunidadmedida())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idunidadmedida not found"));
        producto.setIdunidadmedida(idunidadmedida);
        return producto;
    }

}
