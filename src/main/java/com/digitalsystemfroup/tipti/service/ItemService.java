package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.request.CreateProveedorREQUEST;
import com.digitalsystemfroup.request.productos.CreateInventarioREQUEST;
import com.digitalsystemfroup.request.productos.CreateProductsItemsREQUEST;
import com.digitalsystemfroup.request.productos.InventarioREQUEST;
import com.digitalsystemfroup.request.productos.ProductItemREQUEST;
import com.digitalsystemfroup.tipti.domain.Bodega;
import com.digitalsystemfroup.tipti.domain.Categoria;
import com.digitalsystemfroup.tipti.domain.Detalleorden;
import com.digitalsystemfroup.tipti.domain.Detalleprecio;
import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Fotografiaitem;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Marca;
import com.digitalsystemfroup.tipti.domain.Movimientobodegaitem;
import com.digitalsystemfroup.tipti.domain.Persona;
import com.digitalsystemfroup.tipti.domain.Producto;
import com.digitalsystemfroup.tipti.domain.Proveedor;
import com.digitalsystemfroup.tipti.domain.Saldobodegaitem;
import com.digitalsystemfroup.tipti.domain.Tipomovimiento;
import com.digitalsystemfroup.tipti.domain.Tipoproducto;
import com.digitalsystemfroup.tipti.domain.Unidadmedida;
import com.digitalsystemfroup.tipti.exception.ExceptionHandling;
import com.digitalsystemfroup.tipti.model.ActualizarSaldoDTO;
import com.digitalsystemfroup.tipti.model.ConsultaItemsDTO;
import com.digitalsystemfroup.tipti.model.DesactivarItemDTO;
import com.digitalsystemfroup.tipti.model.DetalleprecioDTO;
import com.digitalsystemfroup.tipti.model.FiltrarProductosDTO;
import com.digitalsystemfroup.tipti.model.FotografiaitemDTO;
import com.digitalsystemfroup.tipti.model.ItemConsulta;
import com.digitalsystemfroup.tipti.model.ItemDTO;
import com.digitalsystemfroup.tipti.model.ItemDesactivarDTO;
import com.digitalsystemfroup.tipti.model.ItemsConsultaDTO;
import com.digitalsystemfroup.tipti.model.ItemsSaldos;
import com.digitalsystemfroup.tipti.model.MovimientobodegaitemDTO;
import com.digitalsystemfroup.tipti.model.ProductoDTO;
import com.digitalsystemfroup.tipti.model.SaldobodegaitemDTO;
import com.digitalsystemfroup.tipti.repos.BodegaRepository;
import com.digitalsystemfroup.tipti.repos.CategoriaRepository;
import com.digitalsystemfroup.tipti.repos.DetalleprecioRepository;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.FotografiaitemRepository;
import com.digitalsystemfroup.tipti.repos.ItemRepository;
import com.digitalsystemfroup.tipti.repos.MarcaRepository;
import com.digitalsystemfroup.tipti.repos.MovimientobodegaitemRepository;
import com.digitalsystemfroup.tipti.repos.ProductoRepository;
import com.digitalsystemfroup.tipti.repos.SaldobodegaitemRepository;
import com.digitalsystemfroup.tipti.repos.TipomovimientoRepository;
import com.digitalsystemfroup.tipti.repos.TipoproductoRepository;
import com.digitalsystemfroup.tipti.repos.UnidadmedidaRepository;
import com.digitalsystemfroup.tipti.utils.EcReturn;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springdoc.core.converters.models.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final MarcaRepository marcaRepository;
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final EmpresaRepository empresaRepository;
    private final TipoproductoRepository tipoproductoRepository;
    private final UnidadmedidaRepository unidadmedidaRepository;
    private final BodegaRepository bodegaRepository;
    private final DetalleprecioRepository detalleprecioRepository;
    private final SaldobodegaitemRepository saldobodegaitemRepository;
    private final MovimientobodegaitemRepository movimientobodegaitemRepository;
    private final TipomovimientoRepository tipomovimientoRepository;
    private final FotografiaitemRepository fotografiaitemRepository;
    

    public ItemService(final ItemRepository itemRepository, final MarcaRepository marcaRepository,
            final ProductoRepository productoRepository,
            final CategoriaRepository categoriaRepository,
            final EmpresaRepository empresaRepository,
            final TipoproductoRepository tipoproductoRepository,
            final UnidadmedidaRepository unidadmedidaRepository,
            final DetalleprecioRepository detalleprecioRepository,
            final BodegaRepository bodegaRepository,
            final SaldobodegaitemRepository saldobodegaitemRepository, 
            final MovimientobodegaitemRepository movimientobodegaitemRepository,
            final TipomovimientoRepository tipomovimientoRepository,
            final FotografiaitemRepository fotografiaitemRepository
           ) {
	        this.itemRepository = itemRepository;
	        this.marcaRepository = marcaRepository;
	        this.productoRepository = productoRepository;
	        this.categoriaRepository = categoriaRepository;
	        this.empresaRepository = empresaRepository;
	        this.tipoproductoRepository = tipoproductoRepository;
	        this.unidadmedidaRepository = unidadmedidaRepository;
	        this.bodegaRepository = bodegaRepository;
	        this.detalleprecioRepository = detalleprecioRepository;
	        this.saldobodegaitemRepository = saldobodegaitemRepository;
	        this.movimientobodegaitemRepository = movimientobodegaitemRepository;
	        this.tipomovimientoRepository = tipomovimientoRepository;
                this.fotografiaitemRepository = fotografiaitemRepository;
    }

    public List<ItemDTO> findAll() {
        return itemRepository.findAll(Sort.by("iditem"))
                .stream()
                .map(item -> mapToDTO(item, new ItemDTO()))
                .collect(Collectors.toList());
    }

    public ItemDTO get(final Long iditem) {
        return itemRepository.findById(iditem)
                .map(item -> mapToDTO(item, new ItemDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ItemDTO itemDTO) {
        final Item item = new Item();
        mapToEntity(itemDTO, item);
        return itemRepository.save(item).getIditem();
    }

    public void update(final Long iditem, final ItemDTO itemDTO) {
        final Item item = itemRepository.findById(iditem)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(itemDTO, item);
        itemRepository.save(item);
    }

    public void delete(final Long iditem) {
        itemRepository.deleteById(iditem);
    }
    
    
    
    
 public EcReturn createProductsItems(final CreateProductsItemsREQUEST productosItems) {
    	
    	try {
    		
    		EcReturn vl_return = new EcReturn();
    		
    		 for(ProductItemREQUEST productoItem :productosItems.getProductos()) {
    			 
    			 if(productoRepository.existsByCodigoIgnoreCase(productoItem.getProducto().getCodigo())) {
    	    			
    					
    	    	}else {
    	    		
    	    		productoItem.getProducto().setFecharegistro(OffsetDateTime.now().toString());
    	    		productoItem.getProducto().setFechamodificacion(OffsetDateTime.now().toString());
    	    		productoItem.getItem().setFecharegistro(OffsetDateTime.now().toString());
    	    		productoItem.getItem().setFechamodificacion(OffsetDateTime.now().toString());
    	    		final Producto producto = new Producto();
    	            mapToEntityProducto(productoItem.getProducto(), producto);
    	            productoRepository.save(producto).getIdproducto();
    	            productoItem.getItem().setIdproducto(producto.getIdproducto());
    	            final Item item = new Item();
    	            mapToEntity(productoItem.getItem(), item);
    	            itemRepository.save(item).getIditem();
    	            productoItem.getProducto().setIdproducto(producto.getIdproducto());
    	            productoItem.getItem().setIditem(item.getIditem());
    	    		
    	    	}
    			 
    		 }
    		
    		
    		vl_return.setCorrectProcess(true);
    		vl_return.setData(productosItems);
    		vl_return.setMessage("Datos registrados");
    		
        	return vl_return;
        	
    		
			
    	} catch (Exception err) {
            return ExceptionHandling.get(err);
        }
    	
    }
 
 
 public EcReturn actualizarItems(final ActualizarSaldoDTO productosItems) {
	 
	 EcReturn vl_return = new EcReturn();
	 
	 Map<String, Object> jsonReturn = new HashMap<>();
	 
	 final List<ItemsSaldos> itemIngresados= new ArrayList<ItemsSaldos>() ;
	 
	 final List<ItemsSaldos> itemErroneos= new ArrayList<ItemsSaldos>();
	 
	 final Optional<Empresa> empresa =  empresaRepository.findById(productosItems.getIdempresa());
	 
	 if(empresa==null) {
		 vl_return.setCorrectProcess(false);
		 vl_return.setMessage("No se reconoce la empresa");
		 
		 return vl_return;
	 }
	 
	 
	 try {
		 
		 for(ItemsSaldos producto :productosItems.getSaldos()) {
			 
			 if(producto.getIditem()!=null && producto.getIditem()>0) {
				 
				 final Optional<Item> item =  itemRepository.findById(producto.getIditem());
				 final Optional<Bodega> bodega =  bodegaRepository.findById(productosItems.getIdBodega());
				 
				 
				 final List<Saldobodegaitem> saldobodegaitem = saldobodegaitemRepository.findByIditemAndIdbodega(item,bodega);
				 
				 if(saldobodegaitem!=null && saldobodegaitem.size() >0) {
					 
					 saldobodegaitem.get(0).setSaldo(producto.getSaldo());
					 saldobodegaitem.get(0).setSaldominimo(producto.getSaldominimo());
					 saldobodegaitemRepository.save(saldobodegaitem.get(0));
					 itemIngresados.add(producto);
				 }else {
					 
					 itemErroneos.add(producto);
				 }
				 
				 
				 
			 }else {
				 

					 final List<Producto> prod=productoRepository.findByCodigoAndIdempresa(producto.getCodigo(),empresa);
					 
					 if(prod!=null && prod.size() >0) {
						 
						 final List<Item> item =  itemRepository.findByIdproducto(prod.get(0));

                                                
           
						 
						 if(item!=null && item.size() >0) {
							
							 final Optional<Item> itemPro =  itemRepository.findById(item.get(0).getIditem());
							 final Optional<Bodega> bodega =  bodegaRepository.findById(productosItems.getIdBodega());
							 
							 final List<Saldobodegaitem> saldobodegaitem = saldobodegaitemRepository.findByIditemAndIdbodega(itemPro,bodega);
					
                                                         final List<Detalleprecio> detalleprecio = detalleprecioRepository.findByIditem(item.get(0));

							 if(saldobodegaitem!=null && saldobodegaitem.size() >0) {
								 saldobodegaitem.get(0).setSaldo(producto.getSaldo());
								 saldobodegaitem.get(0).setSaldominimo(producto.getSaldominimo());
								 saldobodegaitemRepository.save(saldobodegaitem.get(0));

                                                                 if(detalleprecio!=null && detalleprecio.size()>0){
                                                                        detalleprecio.get(0).setPrecionoafiliado(producto.getPrecionoafiliado());
                                                                        detalleprecio.get(0).setPrecioafiliado(producto.getPrecioafiliado());
                                                                        detalleprecioRepository.save(detalleprecio.get(0));
                                                                 }
                                                                 

								 itemIngresados.add(producto);
							 }else {
								
								 itemErroneos.add(producto);
							 }
							 
						 }else {
						
							 itemErroneos.add(producto);
						 }
						 
					 }else {
					
						 itemErroneos.add(producto);
					 }
				
			 
			 }
			 
		 }
		 
		 vl_return.setCorrectProcess(true);
		 jsonReturn.put("Ingresados", itemIngresados);
		 jsonReturn.put("Erroneos", itemErroneos);
		 vl_return.setData(jsonReturn);
		 return vl_return;
		
	} catch (Exception err) {
		 return ExceptionHandling.get(err);
	}
	 
	
	 
	 
	
 }

 
 
 public EcReturn desactivarItems(final DesactivarItemDTO productosItems) {
	 
	 EcReturn vl_return = new EcReturn();
	 
	 Map<String, Object> jsonReturn = new HashMap<>();
	 
	 final List<ItemDesactivarDTO> itemIngresados= new ArrayList<ItemDesactivarDTO>() ;
	 
	 final List<ItemDesactivarDTO> itemErroneos= new ArrayList<ItemDesactivarDTO>();
	 
	 final Optional<Empresa> empresa =  empresaRepository.findById(productosItems.getIdempresa());
	 
	 if(empresa==null) {
		 vl_return.setCorrectProcess(false);
		 vl_return.setMessage("No se reconoce la empresa");
		 
		 return vl_return;
	 }
	 
	 
	 try {
		 
		 for(ItemDesactivarDTO producto:productosItems.getItems()) {
			 
				 

					 final List<Producto> prod=productoRepository.findByCodigoAndIdempresa(producto.getCodigo(),empresa);
					 
					 if(prod!=null && prod.size() >0) {
						 
						 final List<Item> item =  itemRepository.findByIdproducto(prod.get(0));

						 if(item!=null && item.size() >0) {
							
							 Long idItem=item.get(0).getIditem();
							
							 Item itemPro = itemRepository.findById(idItem)
						                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

							 if(itemPro!=null ) {
								 
								 itemPro.setEstado(producto.isDisponible()==true ? "ACT":"INA");
								 itemPro.setNovedad(producto.getMotivo());
								 itemPro.setNomostrarenapp(producto.isNomostrarenapp());
								 itemRepository.save(itemPro);
								

								 itemIngresados.add(producto);
							 }else {
								
								 itemErroneos.add(producto);
							 }
							 
						 }else {
						
							 itemErroneos.add(producto);
						 }
						 
					 }else {
					
						 itemErroneos.add(producto);
					 }
				
			 
			 
			 
		 }
		 
		 vl_return.setCorrectProcess(true);
		 jsonReturn.put("Ingresados", itemIngresados);
		 jsonReturn.put("Erroneos", itemErroneos);
		 vl_return.setData(jsonReturn);
		 return vl_return;
		
	} catch (Exception err) {
		 return ExceptionHandling.get(err);
	} 
	
 }

 

 public EcReturn itemsCategorias(final ConsultaItemsDTO consulta,org.springframework.data.domain.Pageable pageable ) {

        try {

                EcReturn vl_return = new EcReturn();
                
                consulta.setTexto(consulta.getTexto().replace(" ", "%"));

                
                List<ItemConsulta> itemConsulta=new ArrayList<ItemConsulta>();
                
                FiltrarProductosDTO dto=new FiltrarProductosDTO();
                
                Map<String, Object> jsonReturn = new HashMap<>();
               
                
                if(consulta.getIdCategoria()==0 && consulta.getIdSubcategoria()==0) {
                	
                	 Page<Object[]> reportDetails = itemRepository.ItemsTodoPage(consulta.getIdCategoria(),pageable);
                	 
                	 dto.setTotalElemets(reportDetails.getTotalElements());
                	 dto.setTotalPages(reportDetails.getTotalPages()-1);
                	 dto.setTotalSize(reportDetails.getSize());
                	 
               
                	
                     for (Object[] reportDetail : reportDetails) {
                     	Item Item = (Item) reportDetail[0];
                     	Saldobodegaitem Saldo = (Saldobodegaitem) reportDetail[1];
                     	Detalleprecio Detalleprecio=(Detalleprecio) reportDetail[2];
                     	
                     	ItemDTO item  =new ItemDTO();
                     	item = mapToDTO(Item,item);
                     	
                     	SaldobodegaitemDTO saldo=new SaldobodegaitemDTO();
                     	saldo=mapToDTOSaldo(Saldo,saldo);
                     	
                     	DetalleprecioDTO detalle  =new DetalleprecioDTO();
                     	detalle = mapToDTODetallePrecio(Detalleprecio,detalle);
                     	
                     	ItemConsulta i=new ItemConsulta();
                     	i.setItem(item);
                     	i.setSaldo(saldo);
                     	i.setDetalleprecio(detalle);
                     	
                     	itemConsulta.add(i);
                 
                      }
                }
                
                if(consulta.getIdCategoria()>0 && consulta.getIdSubcategoria()>0) {
                	
                	 Page<Object[]> reportDetails = itemRepository.ItemsCategoriaSubcatego(consulta.getIdCategoria(),consulta.getIdSubcategoria(),consulta.getTexto(),pageable);
                	 dto.setTotalElemets(reportDetails.getTotalElements());
                	 dto.setTotalPages(reportDetails.getTotalPages()-1);
                	 dto.setTotalSize(reportDetails.getSize());
                	 for (Object[] reportDetail : reportDetails) {
                     	Item Item = (Item) reportDetail[0];
                     	Saldobodegaitem Saldo = (Saldobodegaitem) reportDetail[1];
                     	Detalleprecio Detalleprecio=(Detalleprecio) reportDetail[2];
                     	
                     	ItemDTO item  =new ItemDTO();
                     	item = mapToDTO(Item,item);
                     	
                     	SaldobodegaitemDTO saldo=new SaldobodegaitemDTO();
                     	saldo=mapToDTOSaldo(Saldo,saldo);
                     	
                     	DetalleprecioDTO detalle  =new DetalleprecioDTO();
                     	detalle = mapToDTODetallePrecio(Detalleprecio,detalle);
                     	
                     	ItemConsulta i=new ItemConsulta();
                     	i.setItem(item);
                     	i.setSaldo(saldo);
                     	i.setDetalleprecio(detalle);
                     	
                     	itemConsulta.add(i);
                 
                      }
             
                	
                }
                
                if(consulta.getIdCategoria()>0 && consulta.getIdSubcategoria()==0) {
                	
                	 Page<Object[]> reportDetails = itemRepository.ItemsCategoria(consulta.getIdCategoria(),consulta.getTexto(),pageable);
                	 dto.setTotalElemets(reportDetails.getTotalElements());
                	 dto.setTotalPages(reportDetails.getTotalPages()-1);
                	 dto.setTotalSize(reportDetails.getSize());
                	 for (Object[] reportDetail : reportDetails) {
                     	Item Item = (Item) reportDetail[0];
                     	Saldobodegaitem Saldo = (Saldobodegaitem) reportDetail[1];
                     	Detalleprecio Detalleprecio=(Detalleprecio) reportDetail[2];
                     	
                     	ItemDTO item  =new ItemDTO();
                     	item = mapToDTO(Item,item);
                     	
                     	SaldobodegaitemDTO saldo=new SaldobodegaitemDTO();
                     	saldo=mapToDTOSaldo(Saldo,saldo);
                     	
                     	DetalleprecioDTO detalle  =new DetalleprecioDTO();
                     	detalle = mapToDTODetallePrecio(Detalleprecio,detalle);
                     	
                     	ItemConsulta i=new ItemConsulta();
                     	i.setItem(item);
                     	i.setSaldo(saldo);
                     	i.setDetalleprecio(detalle);
                     	
                     	itemConsulta.add(i);
                 
                      }
                	
                	
                }
                
                if(consulta.getIdCategoria()==0 && consulta.getIdSubcategoria()>0) {
                	
                	Page<Object[]> reportDetails = itemRepository.ItemsSubcatego(consulta.getIdSubcategoria(),consulta.getTexto(),pageable);
                	 dto.setTotalElemets(reportDetails.getTotalElements());
                	 dto.setTotalPages(reportDetails.getTotalPages()-1);
                	 dto.setTotalSize(reportDetails.getSize());
                	for (Object[] reportDetail : reportDetails) {
                    	Item Item = (Item) reportDetail[0];
                    	Saldobodegaitem Saldo = (Saldobodegaitem) reportDetail[1];
                    	Detalleprecio Detalleprecio=(Detalleprecio) reportDetail[2];
                    	
                    	ItemDTO item  =new ItemDTO();
                    	item = mapToDTO(Item,item);
                    	
                    	SaldobodegaitemDTO saldo=new SaldobodegaitemDTO();
                    	saldo=mapToDTOSaldo(Saldo,saldo);
                    	
                    	DetalleprecioDTO detalle  =new DetalleprecioDTO();
                    	detalle = mapToDTODetallePrecio(Detalleprecio,detalle);
                    	
                    	ItemConsulta i=new ItemConsulta();
                    	i.setItem(item);
                    	i.setSaldo(saldo);
                    	i.setDetalleprecio(detalle);
                    	
                    	itemConsulta.add(i);
                
                     }

                	
                }
                
                
               
                
                dto.setItemConsulta(itemConsulta);
                vl_return.setData(dto);
                
                
                return vl_return;
                
        } catch (Exception err) {
                return ExceptionHandling.get(err);
        }

 }
 
 public EcReturn createInventario(final CreateInventarioREQUEST productosItems) {
 	
 	try {
 		
 		EcReturn vl_return = new EcReturn();
 		
 		 for(InventarioREQUEST productoItem :productosItems.getProductos()) {
 			 
 			 if(productoRepository.existsByCodigoIgnoreCase(productoItem.getProducto().getCodigo())) {
 	    			
 					
 	    	}else {
 	    		
 	    		productoItem.getProducto().setFecharegistro(OffsetDateTime.now().toString());
 	    		productoItem.getProducto().setFechamodificacion(OffsetDateTime.now().toString());
 	    		productoItem.getProducto().setIdempresa(productosItems.getIdempresa());
 	    		productoItem.getProducto().setIdempresasucursal(productosItems.getIdempresasucursal());
 	    		productoItem.getProducto().setIdusuariocrea(productosItems.getIdUsuario());
 	    		productoItem.getProducto().setIdusuariomodifica(productosItems.getIdUsuario());
 	    		productoItem.getProducto().setIplog(productosItems.getIplog());
 	    		
 	    		productoItem.getItem().setFecharegistro(OffsetDateTime.now().toString());
 	    		productoItem.getItem().setFechamodificacion(OffsetDateTime.now().toString());
 	    		productoItem.getItem().setIdempresasucursal(productosItems.getIdempresasucursal());
 	    		productoItem.getItem().setIdusuariocrea(productosItems.getIdUsuario());
 	    		productoItem.getItem().setIdusuariomodifica(productosItems.getIdUsuario());
 	    		productoItem.getItem().setIplog(productosItems.getIplog());
 	    		
 	    		productoItem.getPrecio().setFecharegistro(OffsetDateTime.now().toString());
 	    		productoItem.getPrecio().setFechamodificacion(OffsetDateTime.now().toString());
 	    		productoItem.getPrecio().setIdempresasucursal(productosItems.getIdempresasucursal());
 	    		productoItem.getPrecio().setIdusuariocrea(productosItems.getIdUsuario());
 	    		productoItem.getPrecio().setIdusuariomodifica(productosItems.getIdUsuario());
 	    		productoItem.getPrecio().setIplog(productosItems.getIplog());
 	    		
 	    		
 	    		productoItem.getSaldo().setFecharegistro(OffsetDateTime.now().toString());
 	    		productoItem.getSaldo().setFechamodificacion(OffsetDateTime.now().toString());
 	    		productoItem.getSaldo().setIdempresasucursal(productosItems.getIdempresasucursal());
 	    		productoItem.getSaldo().setIdusuariocrea(productosItems.getIdUsuario());
 	    		productoItem.getSaldo().setIdusuariomodifica(productosItems.getIdUsuario());
 	    		productoItem.getSaldo().setIplog(productosItems.getIplog());
 	    		productoItem.getSaldo().setIdbodega(productosItems.getIdBodega());
 	    		
 	    		
 	    		// GUARDO EL PRODUCTO
 	    		final Producto producto = new Producto();
 	            mapToEntityProducto(productoItem.getProducto(), producto);
 	            productoRepository.save(producto).getIdproducto();
 	            productoItem.getItem().setIdproducto(producto.getIdproducto());
 	            //GUARDO EL ITEM
 	            final Item item = new Item();
 	            mapToEntity(productoItem.getItem(), item);
 	            itemRepository.save(item).getIditem();
 	            productoItem.getProducto().setIdproducto(producto.getIdproducto());
 	            productoItem.getItem().setIditem(item.getIditem());
 	            //GUARDO EL PRECIO
 	           final Detalleprecio detalleprecio = new Detalleprecio();
 	           productoItem.getPrecio().setIditem(item.getIditem());
 	           mapToEntityPrecio(productoItem.getPrecio(), detalleprecio);
 	           detalleprecioRepository.save(detalleprecio).getIddetalleprecio();
 	           productoItem.getPrecio().setIddetalleprecio(detalleprecio.getIddetalleprecio());
 	           //GUARDO EL SALDO
 	           productoItem.getSaldo().setIditem(item.getIditem());
 	           final Saldobodegaitem saldobodegaitem = new Saldobodegaitem();
 	           mapToEntitySaldo(productoItem.getSaldo(), saldobodegaitem);
 	           saldobodegaitemRepository.save(saldobodegaitem).getIdsaldobodegaitem();
 	           productoItem.getSaldo().setIdsaldobodegaitem(saldobodegaitem.getIdsaldobodegaitem());
 	           //GUARDAR EL MOVIMIENTO EN LA BODEGA
 	           
 	          MovimientobodegaitemDTO movimientoDTO =new MovimientobodegaitemDTO();
 	         movimientoDTO.setDescripciontipomovimiento(null);
		 	 movimientoDTO.setDescripcion("CARGA INICIAL");
		 	 movimientoDTO.setCantidad(saldobodegaitem.getSaldo());
		 	 movimientoDTO.setSaldo(saldobodegaitem.getSaldo());
		 	 movimientoDTO.setPreciounitario(detalleprecio.getPrecionoafiliado());
		 	 movimientoDTO.setPreciocosto(detalleprecio.getPreciocosto());
		 	 movimientoDTO.setPrecioinventario(new BigDecimal("0"));
		 	 movimientoDTO.setTotal(new BigDecimal("0"));
		 	 movimientoDTO.setEstado("ACT");
			 movimientoDTO.setIdempresasucursal(productosItems.getIdempresasucursal());
			 movimientoDTO.setFecharegistro(OffsetDateTime.now().toString());
			 movimientoDTO.setFechamodificacion(OffsetDateTime.now().toString());
			 movimientoDTO.setIdusuariocrea(productosItems.getIdUsuario());
			 movimientoDTO.setIdusuariomodifica(productosItems.getIdUsuario());
			 movimientoDTO.setIplog(productosItems.getIplog());
			 movimientoDTO.setIddetalleorden(null);
			 movimientoDTO.setIdsaldobodegaitem(saldobodegaitem.getIdsaldobodegaitem());
			 movimientoDTO.setIdtipomovimiento(new Long(1) );
 	          
 	          final Movimientobodegaitem movimientobodegaitem = new Movimientobodegaitem();
 	          
 	          mapToEntityMovimiento(movimientoDTO,movimientobodegaitem);
 	          movimientobodegaitemRepository.save(movimientobodegaitem).getIdmovimientobodegaitem();

                  FotografiaitemDTO fotografiaitemDTO=new FotografiaitemDTO();
                  fotografiaitemDTO.setIditem(item.getIditem());
                  fotografiaitemDTO.setAnexado(true);
                  fotografiaitemDTO.setEstado("ACT");
                  fotografiaitemDTO.setIdempresasucursal(productosItems.getIdempresasucursal());
                  fotografiaitemDTO.setFecharegistro(OffsetDateTime.now().toString());
                  fotografiaitemDTO.setFechamodificacion(OffsetDateTime.now().toString());
                  fotografiaitemDTO.setIdusuariocrea(productosItems.getIdUsuario());
                  fotografiaitemDTO.setIdusuariomodifica(productosItems.getIdUsuario());
                  fotografiaitemDTO.setIplog(productosItems.getIplog());
                  fotografiaitemDTO.setUrlimagen(productoItem.getItem().getUrlimagen());
 	           //CARGA INICIAL MOVIMIENTO 1

                    final Fotografiaitem fotografiaitem = new Fotografiaitem();
                    mapToEntityFoto(fotografiaitemDTO, fotografiaitem);
                    fotografiaitemRepository.save(fotografiaitem);

                    // -----------------------------IMAGEN 2 ---------------------------------//

                    FotografiaitemDTO fotografiaitemDTO2=new FotografiaitemDTO();
                    fotografiaitemDTO2.setIditem(item.getIditem());
                    fotografiaitemDTO2.setAnexado(true);
                    fotografiaitemDTO2.setEstado("ACT");
                    fotografiaitemDTO2.setIdempresasucursal(productosItems.getIdempresasucursal());
                    fotografiaitemDTO2.setFecharegistro(OffsetDateTime.now().toString());
                    fotografiaitemDTO2.setFechamodificacion(OffsetDateTime.now().toString());
                    fotografiaitemDTO2.setIdusuariocrea(productosItems.getIdUsuario());
                    fotografiaitemDTO2.setIdusuariomodifica(productosItems.getIdUsuario());
                    fotografiaitemDTO2.setIplog(productosItems.getIplog());
                    fotografiaitemDTO2.setUrlimagen(productoItem.getItem().getUrlimagen2());
                      //CARGA INICIAL MOVIMIENTO 1
  
                      final Fotografiaitem fotografiaitem2 = new Fotografiaitem();
                      mapToEntityFoto(fotografiaitemDTO2, fotografiaitem2);
                      fotografiaitemRepository.save(fotografiaitem2);

                      // ---------------------------- imagen 3 ----------------------------------//

                      FotografiaitemDTO fotografiaitemDTO3=new FotografiaitemDTO();
                      fotografiaitemDTO3.setIditem(item.getIditem());
                      fotografiaitemDTO3.setAnexado(true);
                      fotografiaitemDTO3.setEstado("ACT");
                      fotografiaitemDTO3.setIdempresasucursal(productosItems.getIdempresasucursal());
                      fotografiaitemDTO3.setFecharegistro(OffsetDateTime.now().toString());
                      fotografiaitemDTO3.setFechamodificacion(OffsetDateTime.now().toString());
                      fotografiaitemDTO3.setIdusuariocrea(productosItems.getIdUsuario());
                      fotografiaitemDTO3.setIdusuariomodifica(productosItems.getIdUsuario());
                      fotografiaitemDTO3.setIplog(productosItems.getIplog());
                      fotografiaitemDTO3.setUrlimagen(productoItem.getItem().getUrlimagen3());
                        //CARGA INICIAL MOVIMIENTO 1
    
                        final Fotografiaitem fotografiaitem3 = new Fotografiaitem();
                        mapToEntityFoto(fotografiaitemDTO3, fotografiaitem3);
                        fotografiaitemRepository.save(fotografiaitem3);

 	    	}
 			 
 		 }
 		
 		
 		vl_return.setCorrectProcess(true);
 		vl_return.setData(productosItems);
 		vl_return.setMessage("Datos registrados");
 		
     	return vl_return;
     	
 		
			
 	} catch (Exception err) {
         return ExceptionHandling.get(err);
     }
 	
 }


 
 

    private ItemDTO mapToDTO(final Item item, final ItemDTO itemDTO) {
        itemDTO.setIditem(item.getIditem());
        itemDTO.setIdmodelo(item.getIdmodelo());
        itemDTO.setCodigointerno(item.getCodigointerno());
        itemDTO.setCodigoexterno(item.getCodigoexterno());
        itemDTO.setNombre(item.getNombre());
        itemDTO.setDescripcion(item.getDescripcion());
        itemDTO.setCaracteristica(item.getCaracteristica());
        itemDTO.setMedida(item.getMedida());
        itemDTO.setCantidadminimamayoreo(item.getCantidadminimamayoreo());
        itemDTO.setAplicapromocion(item.getAplicapromocion());
        itemDTO.setEstado(item.getEstado());
        itemDTO.setIdempresasucursal(item.getIdempresasucursal());
        itemDTO.setFecharegistro(item.getFecharegistro().toString());
        itemDTO.setFechamodificacion(item.getFechamodificacion().toString());
        itemDTO.setIdusuariocrea(item.getIdusuariocrea());
        itemDTO.setIdusuariomodifica(item.getIdusuariomodifica());
        itemDTO.setIplog(item.getIplog());
        itemDTO.setIdmarca(item.getIdmarca() == null ? null : item.getIdmarca().getIdmarca());
        itemDTO.setIdproducto(item.getIdproducto() == null ? null : item.getIdproducto().getIdproducto());
        itemDTO.setFabricante(item.getFabricante());
        itemDTO.setStockdisponible(item.getStockdisponible());
        itemDTO.setSuscriptionittem(item.getSuscriptionittem());
        itemDTO.setBulk(item.getBulk());
        itemDTO.setNomostrarenapp(item.getNomostrarenapp());
        itemDTO.setNovedad(item.getNovedad());
        return itemDTO;
    }

    private Item mapToEntity(final ItemDTO itemDTO, final Item item) {
        item.setIdmodelo(itemDTO.getIdmodelo());
        item.setCodigointerno(itemDTO.getCodigointerno());
        item.setCodigoexterno(itemDTO.getCodigoexterno());
        item.setNombre(itemDTO.getNombre());
        item.setDescripcion(itemDTO.getDescripcion());
        item.setCaracteristica(itemDTO.getCaracteristica());
        item.setMedida(itemDTO.getMedida());
        item.setCantidadminimamayoreo(itemDTO.getCantidadminimamayoreo());
        item.setAplicapromocion(itemDTO.getAplicapromocion());
        item.setEstado(itemDTO.getEstado());
        item.setIdempresasucursal(itemDTO.getIdempresasucursal());
        item.setFecharegistro(OffsetDateTime.parse(itemDTO.getFecharegistro().toString()));
        item.setFechamodificacion(OffsetDateTime.parse(itemDTO.getFechamodificacion().toString()));
        item.setIdusuariocrea(itemDTO.getIdusuariocrea());
        item.setIdusuariomodifica(itemDTO.getIdusuariomodifica());
        item.setIplog(itemDTO.getIplog());
        final Marca idmarca = itemDTO.getIdmarca() == null ? null : marcaRepository.findById(itemDTO.getIdmarca())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idmarca not found"));
        item.setIdmarca(idmarca);
        final Producto idproducto = itemDTO.getIdproducto() == null ? null : productoRepository.findById(itemDTO.getIdproducto())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idproducto not found"));
        item.setIdproducto(idproducto);
        item.setFabricante(itemDTO.getFabricante());
        item.setStockdisponible(itemDTO.getStockdisponible());
        item.setSuscriptionittem(itemDTO.getSuscriptionittem());
        item.setBulk(itemDTO.getBulk());
        item.setNomostrarenapp(itemDTO.getNomostrarenapp());
        item.setNovedad(itemDTO.getNovedad());

        return item;
    }
    
    private Producto mapToEntityProducto(final ProductoDTO productoDTO, final Producto producto) {
        producto.setIdsubcategoria(productoDTO.getIdsubcategoria());
        producto.setCodigo(productoDTO.getCodigo());
        producto.setNombre(productoDTO.getNombre());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setSecuencial(productoDTO.getSecuencial());
        producto.setAplicaiva(productoDTO.getAplicaiva());
        producto.setAplicadescuento(productoDTO.getAplicadescuento());
        producto.setIdiva(productoDTO.getIdiva());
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
    
    private Detalleprecio mapToEntityPrecio(final DetalleprecioDTO detalleprecioDTO,
            final Detalleprecio detalleprecio) {
        detalleprecio.setPreciocosto(detalleprecioDTO.getPreciocosto());
        detalleprecio.setPrecionoafiliado(detalleprecioDTO.getPrecionoafiliado());
        detalleprecio.setPrecioafiliado(detalleprecioDTO.getPrecioafiliado());
        detalleprecio.setPrecionoafiliadofinal(detalleprecioDTO.getPrecionoafiliadofinal());
        detalleprecio.setPrecioafiliadofinal(detalleprecioDTO.getPrecioafiliadofinal());
        detalleprecio.setPreciopromocion(detalleprecioDTO.getPreciopromocion());
        detalleprecio.setCantidadpormayor(detalleprecioDTO.getCantidadpormayor());
        detalleprecio.setComentario(detalleprecioDTO.getComentario());
        detalleprecio.setFechainicio(OffsetDateTime.parse(detalleprecioDTO.getFechainicio().toString()));
        detalleprecio.setFechafin(OffsetDateTime.parse(detalleprecioDTO.getFechafin().toString()));
        detalleprecio.setAplicapromocion(detalleprecioDTO.getAplicapromocion());
        detalleprecio.setFechainiciopromocion(OffsetDateTime.parse(detalleprecioDTO.getFechainiciopromocion().toString()));
        detalleprecio.setFechafinpromocion(OffsetDateTime.parse(detalleprecioDTO.getFechafinpromocion().toString()));
        detalleprecio.setEstado(detalleprecioDTO.getEstado());
        detalleprecio.setIdempresasucursal(detalleprecioDTO.getIdempresasucursal());
        detalleprecio.setFecharegistro(OffsetDateTime.parse(detalleprecioDTO.getFecharegistro().toString()));
        detalleprecio.setFechamodificacion(OffsetDateTime.parse(detalleprecioDTO.getFechamodificacion().toString()));
        detalleprecio.setIdusuariocrea(detalleprecioDTO.getIdusuariocrea());
        detalleprecio.setIdusuariomodifica(detalleprecioDTO.getIdusuariomodifica());
        detalleprecio.setIplog(detalleprecioDTO.getIplog());
        final Item iditem = detalleprecioDTO.getIditem() == null ? null : itemRepository.findById(detalleprecioDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        detalleprecio.setIditem(iditem);
        return detalleprecio;
    }
    
    private Saldobodegaitem mapToEntitySaldo(final SaldobodegaitemDTO saldobodegaitemDTO,
            final Saldobodegaitem saldobodegaitem) {
        saldobodegaitem.setSaldo(saldobodegaitemDTO.getSaldo());
        saldobodegaitem.setSaldominimo(saldobodegaitemDTO.getSaldominimo());
        saldobodegaitem.setMailalerta(saldobodegaitemDTO.getMailalerta());
        saldobodegaitem.setEstado(saldobodegaitemDTO.getEstado());
        saldobodegaitem.setIdempresasucursal(saldobodegaitemDTO.getIdempresasucursal());
        saldobodegaitem.setFecharegistro(OffsetDateTime.parse(saldobodegaitemDTO.getFecharegistro().toString()));
        saldobodegaitem.setFechamodificacion(OffsetDateTime.parse(saldobodegaitemDTO.getFechamodificacion().toString()));
        saldobodegaitem.setIdusuariocrea(saldobodegaitemDTO.getIdusuariocrea());
        saldobodegaitem.setIdusuariomodifica(saldobodegaitemDTO.getIdusuariomodifica());
        saldobodegaitem.setIplog(saldobodegaitemDTO.getIplog());
        final Bodega idbodega = saldobodegaitemDTO.getIdbodega() == null ? null : bodegaRepository.findById(saldobodegaitemDTO.getIdbodega())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idbodega not found"));
        saldobodegaitem.setIdbodega(idbodega);
        final Item iditem = saldobodegaitemDTO.getIditem() == null ? null : itemRepository.findById(saldobodegaitemDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        saldobodegaitem.setIditem(iditem);
        return saldobodegaitem;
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
    
    private Saldobodegaitem mapToEntityBodega(final SaldobodegaitemDTO saldobodegaitemDTO,
            final Saldobodegaitem saldobodegaitem) {
        saldobodegaitem.setSaldo(saldobodegaitemDTO.getSaldo());
        saldobodegaitem.setSaldominimo(saldobodegaitemDTO.getSaldominimo());
        saldobodegaitem.setMailalerta(saldobodegaitemDTO.getMailalerta());
        saldobodegaitem.setEstado(saldobodegaitemDTO.getEstado());
        saldobodegaitem.setIdempresasucursal(saldobodegaitemDTO.getIdempresasucursal());
        saldobodegaitem.setFecharegistro(OffsetDateTime.parse(saldobodegaitemDTO.getFecharegistro().toString()));
        saldobodegaitem.setFechamodificacion(OffsetDateTime.parse(saldobodegaitemDTO.getFechamodificacion().toString()));
        saldobodegaitem.setIdusuariocrea(saldobodegaitemDTO.getIdusuariocrea());
        saldobodegaitem.setIdusuariomodifica(saldobodegaitemDTO.getIdusuariomodifica());
        saldobodegaitem.setIplog(saldobodegaitemDTO.getIplog());
        final Bodega idbodega = saldobodegaitemDTO.getIdbodega() == null ? null : bodegaRepository.findById(saldobodegaitemDTO.getIdbodega())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idbodega not found"));
        saldobodegaitem.setIdbodega(idbodega);
        final Item iditem = saldobodegaitemDTO.getIditem() == null ? null : itemRepository.findById(saldobodegaitemDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        saldobodegaitem.setIditem(iditem);
        return saldobodegaitem;
    }

    private Fotografiaitem mapToEntityFoto(final FotografiaitemDTO fotografiaitemDTO,
            final Fotografiaitem fotografiaitem) {
        fotografiaitem.setIddocumento(fotografiaitemDTO.getIddocumento());
        fotografiaitem.setAnexado(fotografiaitemDTO.getAnexado());
        fotografiaitem.setEstado(fotografiaitemDTO.getEstado());
        fotografiaitem.setIdempresasucursal(fotografiaitemDTO.getIdempresasucursal());
        fotografiaitem.setFecharegistro(OffsetDateTime.parse(fotografiaitemDTO.getFecharegistro().toString()));
        fotografiaitem.setFechamodificacion(OffsetDateTime.parse(fotografiaitemDTO.getFechamodificacion().toString()));
        fotografiaitem.setIdusuariocrea(fotografiaitemDTO.getIdusuariocrea());
        fotografiaitem.setIdusuariomodifica(fotografiaitemDTO.getIdusuariomodifica());
        fotografiaitem.setIplog(fotografiaitemDTO.getIplog());
        fotografiaitem.setUrlimagen(fotografiaitemDTO.getUrlimagen());
        final Item iditem = fotografiaitemDTO.getIditem() == null ? null : itemRepository.findById(fotografiaitemDTO.getIditem())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "iditem not found"));
        fotografiaitem.setIditem(iditem);
        return fotografiaitem;
    }
    
    private SaldobodegaitemDTO mapToDTOSaldo(final Saldobodegaitem saldobodegaitem,
            final SaldobodegaitemDTO saldobodegaitemDTO) {
        saldobodegaitemDTO.setIdsaldobodegaitem(saldobodegaitem.getIdsaldobodegaitem());
        saldobodegaitemDTO.setSaldo(saldobodegaitem.getSaldo());
        saldobodegaitemDTO.setSaldominimo(saldobodegaitem.getSaldominimo());
        saldobodegaitemDTO.setMailalerta(saldobodegaitem.getMailalerta());
        saldobodegaitemDTO.setEstado(saldobodegaitem.getEstado());
        saldobodegaitemDTO.setIdempresasucursal(saldobodegaitem.getIdempresasucursal());
        saldobodegaitemDTO.setFecharegistro(saldobodegaitem.getFecharegistro().toString());
        saldobodegaitemDTO.setFechamodificacion(saldobodegaitem.getFechamodificacion().toString());
        saldobodegaitemDTO.setIdusuariocrea(saldobodegaitem.getIdusuariocrea());
        saldobodegaitemDTO.setIdusuariomodifica(saldobodegaitem.getIdusuariomodifica());
        saldobodegaitemDTO.setIplog(saldobodegaitem.getIplog());
        saldobodegaitemDTO.setIdbodega(saldobodegaitem.getIdbodega() == null ? null : saldobodegaitem.getIdbodega().getIdbodega());
        saldobodegaitemDTO.setIditem(saldobodegaitem.getIditem() == null ? null : saldobodegaitem.getIditem().getIditem());
        return saldobodegaitemDTO;
    }
    
    private DetalleprecioDTO mapToDTODetallePrecio(final Detalleprecio detalleprecio,
            final DetalleprecioDTO detalleprecioDTO) {
        detalleprecioDTO.setIddetalleprecio(detalleprecio.getIddetalleprecio());
        detalleprecioDTO.setPreciocosto(detalleprecio.getPreciocosto());
        detalleprecioDTO.setPrecionoafiliado(detalleprecio.getPrecionoafiliado());
        detalleprecioDTO.setPrecioafiliado(detalleprecio.getPrecioafiliado());
        detalleprecioDTO.setPrecionoafiliadofinal(detalleprecio.getPrecionoafiliadofinal());
        detalleprecioDTO.setPrecioafiliadofinal(detalleprecio.getPrecioafiliadofinal());
        detalleprecioDTO.setPreciopromocion(detalleprecio.getPreciopromocion());
        detalleprecioDTO.setCantidadpormayor(detalleprecio.getCantidadpormayor());
        detalleprecioDTO.setComentario(detalleprecio.getComentario());
        detalleprecioDTO.setFechainicio(detalleprecio.getFechainicio().toString());
        detalleprecioDTO.setFechafin(detalleprecio.getFechafin().toString());
        detalleprecioDTO.setAplicapromocion(detalleprecio.getAplicapromocion());
        detalleprecioDTO.setFechainiciopromocion(detalleprecio.getFechainiciopromocion().toString());
        detalleprecioDTO.setFechafinpromocion(detalleprecio.getFechafinpromocion().toString());
        detalleprecioDTO.setEstado(detalleprecio.getEstado());
        detalleprecioDTO.setIdempresasucursal(detalleprecio.getIdempresasucursal());
        detalleprecioDTO.setFecharegistro(detalleprecio.getFecharegistro().toString());
        detalleprecioDTO.setFechamodificacion(detalleprecio.getFechamodificacion().toString());
        detalleprecioDTO.setIdusuariocrea(detalleprecio.getIdusuariocrea());
        detalleprecioDTO.setIdusuariomodifica(detalleprecio.getIdusuariomodifica());
        detalleprecioDTO.setIplog(detalleprecio.getIplog());
        detalleprecioDTO.setIditem(detalleprecio.getIditem() == null ? null : detalleprecio.getIditem().getIditem());
        return detalleprecioDTO;
    }
    
   

}
