package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.request.productos.CreateProductsItemsREQUEST;
import com.digitalsystemfroup.request.productos.ProductItemREQUEST;
import com.digitalsystemfroup.tipti.domain.Detalleorden;
import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Movimientobodegaitem;
import com.digitalsystemfroup.tipti.domain.Orden;
import com.digitalsystemfroup.tipti.domain.Persona;
import com.digitalsystemfroup.tipti.domain.Producto;
import com.digitalsystemfroup.tipti.domain.Saldobodegaitem;
import com.digitalsystemfroup.tipti.domain.Tipomovimiento;
import com.digitalsystemfroup.tipti.exception.ExceptionHandling;
import com.digitalsystemfroup.tipti.model.DetalleordenDTO;
import com.digitalsystemfroup.tipti.model.IngresaOrdenDTO;
import com.digitalsystemfroup.tipti.model.ItemDTO;
import com.digitalsystemfroup.tipti.model.MovimientobodegaitemDTO;
import com.digitalsystemfroup.tipti.model.OrdenDTO;
import com.digitalsystemfroup.tipti.repos.BodegaRepository;
import com.digitalsystemfroup.tipti.repos.DetalleordenRepository;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;
import com.digitalsystemfroup.tipti.repos.MovimientobodegaitemRepository;
import com.digitalsystemfroup.tipti.repos.OrdenRepository;
import com.digitalsystemfroup.tipti.repos.PersonaRepository;
import com.digitalsystemfroup.tipti.repos.SaldobodegaitemRepository;
import com.digitalsystemfroup.tipti.repos.TipomovimientoRepository;
import com.digitalsystemfroup.tipti.utils.EcReturn;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class OrdenService {

    private final OrdenRepository ordenRepository;
    private final PersonaRepository personaRepository;
    private final EmpresaRepository empresaRepository;
    private final ItemRepository itemRepository;
    private final SaldobodegaitemRepository saldobodegaitemRepository;
    private final MovimientobodegaitemRepository movimientobodegaitemRepository;
    private final TipomovimientoRepository tipomovimientoRepository;
    private final DetalleordenRepository detalleordenRepository;
    private final BodegaRepository bodegaRepository;

    public OrdenService(final ItemRepository itemRepository,
    		final OrdenRepository ordenRepository,
            final PersonaRepository personaRepository, final EmpresaRepository empresaRepository,
            final SaldobodegaitemRepository saldobodegaitemRepository, 
            final BodegaRepository bodegaRepository,
            final MovimientobodegaitemRepository movimientobodegaitemRepository,
            final TipomovimientoRepository tipomovimientoRepository,
            final DetalleordenRepository detalleordenRepository) {
    	
    	this.itemRepository = itemRepository;
        this.ordenRepository = ordenRepository;
        this.personaRepository = personaRepository;
        this.empresaRepository = empresaRepository;
        this.saldobodegaitemRepository = saldobodegaitemRepository;
        this.movimientobodegaitemRepository = movimientobodegaitemRepository;
        this.tipomovimientoRepository = tipomovimientoRepository;
        this.detalleordenRepository = detalleordenRepository;
        this.bodegaRepository = bodegaRepository;
    }

    public List<OrdenDTO> findAll() {
        return ordenRepository.findAll(Sort.by("idorden"))
                .stream()
                .map(orden -> mapToDTO(orden, new OrdenDTO()))
                .collect(Collectors.toList());
    }

    public OrdenDTO get(final Long idorden) {
        return ordenRepository.findById(idorden)
                .map(orden -> mapToDTO(orden, new OrdenDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final OrdenDTO ordenDTO) {
        final Orden orden = new Orden();
        mapToEntity(ordenDTO, orden);
        return ordenRepository.save(orden).getIdorden();
    }
    
   
    
 public EcReturn crearOrden(final IngresaOrdenDTO datosOrden) {
    	
    	try {
    		
    		EcReturn vl_return = new EcReturn();
    		
    		
    		//INGRESAR ORDEN
    		
    		datosOrden.getOrden().setIdempresa(datosOrden.getIdempresa());
    		datosOrden.getOrden().setIdempresasucursal(datosOrden.getIdempresasucursal());
    		datosOrden.getOrden().setIdusuariocrea(datosOrden.getIdUsuario());
    		datosOrden.getOrden().setIdusuariomodifica(datosOrden.getIdUsuario());
    		datosOrden.getOrden().setFecharegistro(OffsetDateTime.now().toString());
    		datosOrden.getOrden().setFechamodificacion(OffsetDateTime.now().toString());
    		datosOrden.getOrden().setIplog(datosOrden.getIplog());
    		
    		 final Orden orden = new Orden();
    	     mapToEntity(datosOrden.getOrden(), orden);
    	     ordenRepository.save(orden).getIdorden();
    		
    		
    		
    		
    		 for(DetalleordenDTO productoItem :datosOrden.getDetalle()) {
    			 
    			 
    			 //GUARDO LA ORDEN
    			 
    			 productoItem.setIdorden(orden.getIdorden());
    			 productoItem.setIdempresasucursal(datosOrden.getIdempresasucursal());
    			 productoItem.setIdusuariocrea(datosOrden.getIdUsuario());
    			 productoItem.setIdusuariomodifica(datosOrden.getIdUsuario());
    			 productoItem.setFecharegistro(OffsetDateTime.now().toString());
    			 productoItem.setFechamodificacion(OffsetDateTime.now().toString());
    			 productoItem.setIplog(datosOrden.getIplog());
    	    		
    			 
    			 final Detalleorden detalleorden = new Detalleorden();
    		        mapToEntityDetelle(productoItem, detalleorden);
    		        detalleordenRepository.save(detalleorden).getIddetalleorden();
    			 
    			 
    		    //Optional<Item> itm =itemRepository.findById(productoItem.getIditem());
    			 
     			List<Saldobodegaitem> item = saldobodegaitemRepository.findByIditemAndIdbodega(itemRepository.findById(productoItem.getIditem()),bodegaRepository.findById(datosOrden.getIdBodega()) );
     			 
     			// 1 ventas
     			
     			int saldo=0;
     			int movimiento=0;
     			String des="";
     			if(datosOrden.getOrden().getTipoorden()==1) {
     				
     				saldo =item.get(0).getSaldo() - productoItem.getCantidad(); 
     				item.get(0).setSaldo(saldo);
     				saldobodegaitemRepository.save(item.get(0));
     				movimiento=3; // entrada
     				//GUARDO EL MOVIMIENTO
     				des="SALIDA";
     				
     			}
     			
     			if (datosOrden.getOrden().getTipoorden()==2) {
     				
     			// 2 compras
         			
         				saldo =item.get(0).getSaldo() + productoItem.getCantidad(); 
         				item.get(0).setSaldo(saldo);
         				saldobodegaitemRepository.save(item.get(0));
         				movimiento=2; //salida
         				des="ENTRADA";
         				
     			}
     			
     			
     			 //GUARDAR EL MOVIMIENTO EN LA BODEGA
  	           
   	          MovimientobodegaitemDTO movimientoDTO =new MovimientobodegaitemDTO();
   	         movimientoDTO.setDescripciontipomovimiento(null);
  		 	 movimientoDTO.setDescripcion(des);
  		 	 movimientoDTO.setCantidad(productoItem.getCantidad());
  		 	 movimientoDTO.setSaldo(saldo);
  		 	 movimientoDTO.setPreciounitario(productoItem.getPrecio());
  		 	 movimientoDTO.setPreciocosto(productoItem.getPrecio());
  		 	 movimientoDTO.setPrecioinventario(new BigDecimal("0"));
  		 	 movimientoDTO.setTotal(new BigDecimal("0"));
  		 	 movimientoDTO.setEstado("ACT");
  			 movimientoDTO.setIdempresasucursal(datosOrden.getIdempresasucursal());
  			 movimientoDTO.setFecharegistro(OffsetDateTime.now().toString());
  			 movimientoDTO.setFechamodificacion(OffsetDateTime.now().toString());
  			 movimientoDTO.setIdusuariocrea(datosOrden.getIdUsuario());
  			 movimientoDTO.setIdusuariomodifica(datosOrden.getIdUsuario());
  			 movimientoDTO.setIplog(datosOrden.getIplog());
  			 movimientoDTO.setIddetalleorden(detalleorden.getIddetalleorden());
  			 movimientoDTO.setIdsaldobodegaitem(item.get(0).getIdsaldobodegaitem());
  			 movimientoDTO.setIdtipomovimiento(new Long(movimiento) );
   	          
   	          final Movimientobodegaitem movimientobodegaitem = new Movimientobodegaitem();
   	          
   	          mapToEntityMovimiento(movimientoDTO,movimientobodegaitem);
   	          movimientobodegaitemRepository.save(movimientobodegaitem).getIdmovimientobodegaitem();
     				
     			
     		 }
    		
    		
    		vl_return.setCorrectProcess(true);
    		vl_return.setData(datosOrden);
    		vl_return.setMessage("Datos registrados");
        	return vl_return;
        	
			
    	} catch (Exception err) {
            return ExceptionHandling.get(err);
        }
    	
    }
 
 

    public void update(final Long idorden, final OrdenDTO ordenDTO) {
        final Orden orden = ordenRepository.findById(idorden)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(ordenDTO, orden);
        ordenRepository.save(orden);
    }

    public void delete(final Long idorden) {
        ordenRepository.deleteById(idorden);
    }

    private OrdenDTO mapToDTO(final Orden orden, final OrdenDTO ordenDTO) {
        ordenDTO.setIdorden(orden.getIdorden());
        ordenDTO.setTipoorden(orden.getTipoorden());
        ordenDTO.setAnio(orden.getAnio());
        ordenDTO.setDescripcion(orden.getDescripcion());
        ordenDTO.setReferenciaexterna(orden.getReferenciaexterna());
        ordenDTO.setSecuencia(orden.getSecuencia());
        ordenDTO.setCodigo(orden.getCodigo());
        ordenDTO.setNumerocomprobante(orden.getNumerocomprobante());
        ordenDTO.setFechaemision(orden.getFechaemision().toString());
        ordenDTO.setObservacion(orden.getObservacion());
        ordenDTO.setSubtotal(orden.getSubtotal());
        ordenDTO.setPorcentajedescuento(orden.getPorcentajedescuento());
        ordenDTO.setDescuento(orden.getDescuento());
        ordenDTO.setPorcentajeimpuesto(orden.getPorcentajeimpuesto());
        ordenDTO.setImpuesto(orden.getImpuesto());
        ordenDTO.setSubtotaltarifacero(orden.getSubtotaltarifacero());
        ordenDTO.setSubtotaltarifaiva(orden.getSubtotaltarifaiva());
        ordenDTO.setTotal(orden.getTotal());
        ordenDTO.setFechavencimiento(orden.getFechavencimiento().toString());
        ordenDTO.setFechamaximadescuento(orden.getFechamaximadescuento().toString());
        ordenDTO.setEstadoorden(orden.getEstadoorden());
        ordenDTO.setEstado(orden.getEstado());
        ordenDTO.setIdempresasucursal(orden.getIdempresasucursal());
        ordenDTO.setFecharegistro(orden.getFecharegistro().toString());
        ordenDTO.setFechamodificacion(orden.getFechamodificacion().toString());
        ordenDTO.setIdusuariocrea(orden.getIdusuariocrea());
        ordenDTO.setIdusuariomodifica(orden.getIdusuariomodifica());
        ordenDTO.setIplog(orden.getIplog());
        ordenDTO.setIdclientefactura(orden.getIdclientefactura() == null ? null : orden.getIdclientefactura().getIdpersona());
        ordenDTO.setIdempresa(orden.getIdempresa() == null ? null : orden.getIdempresa().getIdempresa());
        return ordenDTO;
    }

    private Orden mapToEntity(final OrdenDTO ordenDTO, final Orden orden) {
        orden.setTipoorden(ordenDTO.getTipoorden());
        orden.setAnio(ordenDTO.getAnio());
        orden.setDescripcion(ordenDTO.getDescripcion());
        orden.setReferenciaexterna(ordenDTO.getReferenciaexterna());
        orden.setSecuencia(ordenDTO.getSecuencia());
        orden.setCodigo(ordenDTO.getCodigo());
        orden.setNumerocomprobante(ordenDTO.getNumerocomprobante());
        orden.setFechaemision(OffsetDateTime.parse(ordenDTO.getFechaemision().toString()));
        orden.setObservacion(ordenDTO.getObservacion());
        orden.setSubtotal(ordenDTO.getSubtotal());
        orden.setPorcentajedescuento(ordenDTO.getPorcentajedescuento());
        orden.setDescuento(ordenDTO.getDescuento());
        orden.setPorcentajeimpuesto(ordenDTO.getPorcentajeimpuesto());
        orden.setImpuesto(ordenDTO.getImpuesto());
        orden.setSubtotaltarifacero(ordenDTO.getSubtotaltarifacero());
        orden.setSubtotaltarifaiva(ordenDTO.getSubtotaltarifaiva());
        orden.setTotal(ordenDTO.getTotal());
        orden.setFechavencimiento(OffsetDateTime.parse(ordenDTO.getFechavencimiento().toString()));
        orden.setFechamaximadescuento(OffsetDateTime.parse(ordenDTO.getFechamaximadescuento().toString()));
        orden.setEstadoorden(ordenDTO.getEstadoorden());
        orden.setEstado(ordenDTO.getEstado());
        orden.setIdempresasucursal(ordenDTO.getIdempresasucursal());
        orden.setFecharegistro(OffsetDateTime.parse(ordenDTO.getFecharegistro().toString()));
        orden.setFechamodificacion(OffsetDateTime.parse(ordenDTO.getFechamodificacion().toString()));
        orden.setIdusuariocrea(ordenDTO.getIdusuariocrea());
        orden.setIdusuariomodifica(ordenDTO.getIdusuariomodifica());
        orden.setIplog(ordenDTO.getIplog());
        final Persona idclientefactura = ordenDTO.getIdclientefactura() == null ? null : personaRepository.findById(ordenDTO.getIdclientefactura())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idclientefactura not found"));
        orden.setIdclientefactura(idclientefactura);
        final Empresa idempresa = ordenDTO.getIdempresa() == null ? null : empresaRepository.findById(ordenDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        orden.setIdempresa(idempresa);
        return orden;
    }
    
    private Movimientobodegaitem mapToEntityMovimiento(final MovimientobodegaitemDTO movimientobodegaitemDTO,
            final Movimientobodegaitem movimientobodegaitem) {
        movimientobodegaitem.setDescripciontipomovimiento(movimientobodegaitemDTO.getDescripciontipomovimiento());
        movimientobodegaitem.setDescripcion(movimientobodegaitemDTO.getDescripcion());
        movimientobodegaitem.setCantidad(movimientobodegaitemDTO.getCantidad());
        movimientobodegaitem.setSaldo(movimientobodegaitemDTO.getSaldo());
        movimientobodegaitem.setPreciounitario(movimientobodegaitemDTO.getPreciounitario());
        movimientobodegaitem.setPreciocosto(movimientobodegaitemDTO.getPreciocosto());
        movimientobodegaitem.setPrecioinventario(movimientobodegaitemDTO.getPrecioinventario());
        movimientobodegaitem.setTotal(movimientobodegaitemDTO.getTotal());
        movimientobodegaitem.setEstado(movimientobodegaitemDTO.getEstado());
        movimientobodegaitem.setIdempresasucursal(movimientobodegaitemDTO.getIdempresasucursal());
        movimientobodegaitem.setFecharegistro(OffsetDateTime.parse(movimientobodegaitemDTO.getFecharegistro().toString()));
        movimientobodegaitem.setFechamodificacion(OffsetDateTime.parse(movimientobodegaitemDTO.getFechamodificacion().toString()));
        movimientobodegaitem.setIdusuariocrea(movimientobodegaitemDTO.getIdusuariocrea());
        movimientobodegaitem.setIdusuariomodifica(movimientobodegaitemDTO.getIdusuariomodifica());
        movimientobodegaitem.setIplog(movimientobodegaitemDTO.getIplog());
        final Detalleorden iddetalleorden = movimientobodegaitemDTO.getIddetalleorden() == null ? null : null ;
        movimientobodegaitem.setIddetalleorden(iddetalleorden);
        final Saldobodegaitem idsaldobodegaitem = movimientobodegaitemDTO.getIdsaldobodegaitem() == null ? null : saldobodegaitemRepository.findById(movimientobodegaitemDTO.getIdsaldobodegaitem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idsaldobodegaitem not found"));
        movimientobodegaitem.setIdsaldobodegaitem(idsaldobodegaitem);
        final Tipomovimiento idtipomovimiento = movimientobodegaitemDTO.getIdtipomovimiento() == null ? null : tipomovimientoRepository.findById(movimientobodegaitemDTO.getIdtipomovimiento())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idtipomovimiento not found"));
        movimientobodegaitem.setIdtipomovimiento(idtipomovimiento);
        return movimientobodegaitem;
    }
    
    private Detalleorden mapToEntityDetelle(final DetalleordenDTO detalleordenDTO,
            final Detalleorden detalleorden) {
        detalleorden.setDescripcion(detalleordenDTO.getDescripcion());
        detalleorden.setPrecio(detalleordenDTO.getPrecio());
        detalleorden.setDescuento(detalleordenDTO.getDescuento());
        detalleorden.setCantidad(detalleordenDTO.getCantidad());
        detalleorden.setSubtotal(detalleordenDTO.getSubtotal());
        detalleorden.setPorcentajeimpuesto(detalleordenDTO.getPorcentajeimpuesto());
        detalleorden.setImpuesto(detalleordenDTO.getImpuesto());
        detalleorden.setTotal(detalleordenDTO.getTotal());
        detalleorden.setEstado(detalleordenDTO.getEstado());
        detalleorden.setIdempresasucursal(detalleordenDTO.getIdempresasucursal());
        detalleorden.setFecharegistro(OffsetDateTime.parse(detalleordenDTO.getFecharegistro().toString()));
        detalleorden.setFechamodificacion(OffsetDateTime.parse(detalleordenDTO.getFechamodificacion().toString()));
        detalleorden.setIdusuariocrea(detalleordenDTO.getIdusuariocrea());
        detalleorden.setIdusuariomodifica(detalleordenDTO.getIdusuariomodifica());
        detalleorden.setIplog(detalleordenDTO.getIplog());
        final Item iditem = detalleordenDTO.getIditem() == null ? null : itemRepository.findById(detalleordenDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        detalleorden.setIditem(iditem);
        final Orden idorden = detalleordenDTO.getIdorden() == null ? null : ordenRepository.findById(detalleordenDTO.getIdorden())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idorden not found"));
        detalleorden.setIdorden(idorden);
        return detalleorden;
    }

}
