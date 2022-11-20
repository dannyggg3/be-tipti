package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.request.CreateProveedorREQUEST;
import com.digitalsystemfroup.tipti.domain.Pais;
import com.digitalsystemfroup.tipti.domain.Persona;
import com.digitalsystemfroup.tipti.domain.Proveedor;
import com.digitalsystemfroup.tipti.domain.Usuario;
import com.digitalsystemfroup.tipti.exception.ExceptionHandling;
import com.digitalsystemfroup.tipti.model.LoginDTO;
import com.digitalsystemfroup.tipti.model.PersonaDTO;
import com.digitalsystemfroup.tipti.model.ProveedorDTO;
import com.digitalsystemfroup.tipti.repos.PaisRepository;
import com.digitalsystemfroup.tipti.repos.PersonaRepository;
import com.digitalsystemfroup.tipti.repos.ProveedorRepository;
import com.digitalsystemfroup.tipti.security.ECSecurity;
import com.digitalsystemfroup.tipti.utils.EcReturn;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final PersonaRepository personaRepository;
    private final PaisRepository paisRepository;

    public ProveedorService(final ProveedorRepository proveedorRepository,
            final PersonaRepository personaRepository,
            final PaisRepository paisRepository) {
	        this.proveedorRepository = proveedorRepository;
	        this.personaRepository = personaRepository;
	        this.paisRepository = paisRepository;
    }

    public List<ProveedorDTO> findAll() {
        return proveedorRepository.findAll(Sort.by("idproveedor"))
                .stream()
                .map(proveedor -> mapToDTO(proveedor, new ProveedorDTO()))
                .collect(Collectors.toList());
    }

    public ProveedorDTO get(final Long idproveedor) {
        return proveedorRepository.findById(idproveedor)
                .map(proveedor -> mapToDTO(proveedor, new ProveedorDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ProveedorDTO proveedorDTO) {
        final Proveedor proveedor = new Proveedor();
        mapToEntity(proveedorDTO, proveedor);
        return proveedorRepository.save(proveedor).getIdproveedor();
    }

    public void update(final Long idproveedor, final ProveedorDTO proveedorDTO) {
        final Proveedor proveedor = proveedorRepository.findById(idproveedor)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(proveedorDTO, proveedor);
        proveedorRepository.save(proveedor);
    }

    public void delete(final Long idproveedor) {
        proveedorRepository.deleteById(idproveedor);
    }
    
 public EcReturn createProveedor(final CreateProveedorREQUEST proveedorDTO) {
    	
    	try {
    		
    		EcReturn vl_return = new EcReturn();
    		
    		if(personaRepository.existsByIdentificacionIgnoreCase(proveedorDTO.getPersona().getIdentificacion())) {
    			
    			vl_return.setCorrectProcess(false);
    			vl_return.setMessage("La persona se encuntra registrada");
    			return vl_return;
    		}
    		
    		proveedorDTO.getProveedor().setFecharegistro(OffsetDateTime.now().toString());
    		proveedorDTO.getProveedor().setFechamodificacion(OffsetDateTime.now().toString());
    		
    		proveedorDTO.getPersona().setFecharegistro(OffsetDateTime.now().toString());
    		proveedorDTO.getPersona().setFechamodificacion(OffsetDateTime.now().toString());
    		
    		 final Persona persona = new Persona();
    		 mapToEntityPersona(proveedorDTO.getPersona(), persona);
		     personaRepository.save(persona);
		     
		     proveedorDTO.getProveedor().setIdpersona(persona.getIdpersona());
		     
		     final Proveedor proveedor = new Proveedor();
	        mapToEntity(proveedorDTO.getProveedor(), proveedor);
	        proveedorRepository.save(proveedor);
		        
		        proveedorDTO.getProveedor().setIdproveedor(proveedor.getIdproveedor());
		        proveedorDTO.getPersona().setIdpersona(persona.getIdpersona());
		        
		     final CreateProveedorREQUEST proveedorReturn=new CreateProveedorREQUEST();
		     proveedorReturn.setPersona(proveedorDTO.getPersona());
		     proveedorReturn.setProveedor(proveedorDTO.getProveedor());
		     
    		
    		vl_return.setCorrectProcess(true);
    		vl_return.setData(proveedorReturn);
    		vl_return.setMessage("Datos registrados");
    		
        	return vl_return;
        	
    		
			
    	} catch (Exception err) {
            return ExceptionHandling.get(err);
        }
    	
    }


    private ProveedorDTO mapToDTO(final Proveedor proveedor, final ProveedorDTO proveedorDTO) {
        proveedorDTO.setIdproveedor(proveedor.getIdproveedor());
        proveedorDTO.setCodigo(proveedor.getCodigo());
        proveedorDTO.setTipo(proveedor.getTipo());
        proveedorDTO.setEmailnotificacion(proveedor.getEmailnotificacion());
        proveedorDTO.setNota(proveedor.getNota());
        proveedorDTO.setEstado(proveedor.getEstado());
        proveedorDTO.setIdempresasucursal(proveedor.getIdempresasucursal());
        proveedorDTO.setFecharegistro(proveedor.getFecharegistro().toString());
        proveedorDTO.setFechamodificacion(proveedor.getFechamodificacion().toString());
        proveedorDTO.setIdusuariocrea(proveedor.getIdusuariocrea());
        proveedorDTO.setIdusuariomodifica(proveedor.getIdusuariomodifica());
        proveedorDTO.setIplog(proveedor.getIplog());
        proveedorDTO.setIdpersona(proveedor.getIdpersona() == null ? null : proveedor.getIdpersona().getIdpersona());
        return proveedorDTO;
    }

    private Proveedor mapToEntity(final ProveedorDTO proveedorDTO, final Proveedor proveedor) {
        proveedor.setCodigo(proveedorDTO.getCodigo());
        proveedor.setTipo(proveedorDTO.getTipo());
        proveedor.setEmailnotificacion(proveedorDTO.getEmailnotificacion());
        proveedor.setNota(proveedorDTO.getNota());
        proveedor.setEstado(proveedorDTO.getEstado());
        proveedor.setIdempresasucursal(proveedorDTO.getIdempresasucursal());
        proveedor.setFecharegistro(OffsetDateTime.parse(proveedorDTO.getFecharegistro().toString()));
        proveedor.setFechamodificacion(OffsetDateTime.parse(proveedorDTO.getFechamodificacion().toString()));
        proveedor.setIdusuariocrea(proveedorDTO.getIdusuariocrea());
        proveedor.setIdusuariomodifica(proveedorDTO.getIdusuariomodifica());
        proveedor.setIplog(proveedorDTO.getIplog());
        final Persona idpersona = proveedorDTO.getIdpersona() == null ? null : personaRepository.findById(proveedorDTO.getIdpersona())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idpersona not found"));
        proveedor.setIdpersona(idpersona);
        return proveedor;
    }
    
    Persona mapToEntityPersona(final PersonaDTO personaDTO, final Persona persona) {
        persona.setNombre(personaDTO.getNombre());
        persona.setTipopersona(personaDTO.getTipopersona());
        persona.setNombrecomercial(personaDTO.getNombrecomercial());
        persona.setRazonsocial(personaDTO.getRazonsocial());
        persona.setTipoidentificacion(personaDTO.getTipoidentificacion());
        persona.setIdentificacion(personaDTO.getIdentificacion());
        persona.setDireccion(personaDTO.getDireccion());
        persona.setIdprovincia(personaDTO.getIdprovincia());
        persona.setTelefono(personaDTO.getTelefono());
        persona.setMovil(personaDTO.getMovil());
        persona.setEmail(personaDTO.getEmail());
        persona.setFechanacimiento(personaDTO.getFechanacimiento());
        persona.setSexo(personaDTO.getSexo());
        persona.setGenero(personaDTO.getGenero());
        persona.setIdempresasucursal(personaDTO.getIdempresasucursal());
        persona.setFechamodificacion(OffsetDateTime.parse(personaDTO.getFechamodificacion().toString()));
        persona.setFecharegistro(OffsetDateTime.parse(personaDTO.getFecharegistro().toString()));
        persona.setIdusuariocrea(personaDTO.getIdusuariocrea());
        persona.setIplog(personaDTO.getIplog());
        persona.setIdusuariomodifica(personaDTO.getIdusuariomodifica());
        persona.setEstado(personaDTO.getEstado());
        persona.setApellidos(personaDTO.getApellidos());
        persona.setNombres(personaDTO.getNombres());
        persona.setCodigopostal(personaDTO.getCodigopostal());
        persona.setContactoemergencia(personaDTO.getContactoemergencia());
        persona.setCiudad(personaDTO.getCiudad());
        persona.setIdciudad(personaDTO.getIdciudad());
        persona.setTelefonoemergencia(personaDTO.getTelefonoemergencia());
        final Pais idpais = personaDTO.getIdpais() == null ? null : paisRepository.findById(personaDTO.getIdpais())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idpais not found"));
        persona.setIdpais(idpais);
        return persona;
    }

}
