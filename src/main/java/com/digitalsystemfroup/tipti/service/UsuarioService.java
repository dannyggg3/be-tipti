package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.request.CreteUserREQUEST;
import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Pais;
import com.digitalsystemfroup.tipti.domain.Persona;
import com.digitalsystemfroup.tipti.domain.Rol;
import com.digitalsystemfroup.tipti.domain.Rolusuario;
import com.digitalsystemfroup.tipti.domain.Usuario;
import com.digitalsystemfroup.tipti.exception.ExceptionHandling;
import com.digitalsystemfroup.tipti.model.CreateUserDTO;
import com.digitalsystemfroup.tipti.model.LoginDTO;
import com.digitalsystemfroup.tipti.model.PersonaDTO;
import com.digitalsystemfroup.tipti.model.RolusuarioDTO;
import com.digitalsystemfroup.tipti.model.UsuarioDTO;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.PaisRepository;
import com.digitalsystemfroup.tipti.repos.PersonaRepository;
import com.digitalsystemfroup.tipti.repos.RolRepository;
import com.digitalsystemfroup.tipti.repos.RolusuarioRepository;
import com.digitalsystemfroup.tipti.repos.UsuarioRepository;
import com.digitalsystemfroup.tipti.utils.Cifrador;
import com.digitalsystemfroup.tipti.utils.EcReturn;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.digitalsystemfroup.tipti.security.ECSecurity;


import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmpresaRepository empresaRepository;
    private final PersonaRepository personaRepository;
    private final PaisRepository paisRepository;
    private final RolusuarioRepository rolusuarioRepository;
    private final RolRepository rolRepository;
   

    public UsuarioService(final UsuarioRepository usuarioRepository,
            final EmpresaRepository empresaRepository, final PersonaRepository personaRepository,
            final PaisRepository paisRepository,final RolusuarioRepository rolusuarioRepository,
            final RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.empresaRepository = empresaRepository;
        this.personaRepository = personaRepository;
		this.paisRepository = paisRepository;
		this.rolusuarioRepository =rolusuarioRepository;
		this.rolRepository=rolRepository;
    }

    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll(Sort.by("idusuario"))
                .stream()
                .map(usuario -> mapToDTO(usuario, new UsuarioDTO()))
                .collect(Collectors.toList());
    }

    public UsuarioDTO get(final Long idusuario) {
        return usuarioRepository.findById(idusuario)
                .map(usuario -> mapToDTO(usuario, new UsuarioDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final UsuarioDTO usuarioDTO) {
        final Usuario usuario = new Usuario();
        mapToEntity(usuarioDTO, usuario);
        return usuarioRepository.save(usuario).getIdusuario();
    }

    public void update(final Long idusuario, final UsuarioDTO usuarioDTO) {
        final Usuario usuario = usuarioRepository.findById(idusuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(usuarioDTO, usuario);
        usuarioRepository.save(usuario);
    }

    public void delete(final Long idusuario) {
        usuarioRepository.deleteById(idusuario);
    }
    
    public EcReturn login(final String email, final String clave) {
    	
    	try {
    		
    		EcReturn vl_return = new EcReturn();
    		vl_return.setCorrectProcess(true);
    		
    		 if (email == null && clave == null) {
                 vl_return.setMessage("Ingrese los datos");
                 return vl_return;
             }

             List<Usuario> vl_listUsuario =usuarioRepository.findByUsuarioOrEmail(email, email);


             if (vl_listUsuario == null || vl_listUsuario.size() <= 0) {
                 vl_return.setMessage("No existe el usuario");
                 return vl_return;
             }

             if (vl_listUsuario.size() >= 1) {

                 if (vl_listUsuario.get(0).getClave().trim().equals(clave)) {

                     vl_return.setCorrectProcess(true);

                     ECSecurity ecSecurity = new ECSecurity();
                     String token = ecSecurity.getToken(email);
                     
                     

                     LoginDTO vl_client =new LoginDTO(
                    		 vl_listUsuario.get(0).getIdusuario(),
                    		 vl_listUsuario.get(0).getUsuario(),
                    		 vl_listUsuario.get(0).getDescripcion(),
                    		 vl_listUsuario.get(0).getTiempovigenciaclave(),
                    		 vl_listUsuario.get(0).getCaducaclave(),
                    		 vl_listUsuario.get(0).getActivado(),
                    		 vl_listUsuario.get(0).getFechaactivacion().toString(),
                    		 vl_listUsuario.get(0).getCodigo(),
                    		 vl_listUsuario.get(0).getEmail(),
                    		 vl_listUsuario.get(0).getEstado(),
                    		 vl_listUsuario.get(0).getIdempresasucursal(),
                    		 vl_listUsuario.get(0).getFecharegistro().toString(),
                    		 vl_listUsuario.get(0).getFechamodificacion().toString(),
                    		 vl_listUsuario.get(0).getIdusuariocrea(),
                    		 vl_listUsuario.get(0).getIdusuariomodifica(),
                    		 vl_listUsuario.get(0).getIplog(),
                    		 vl_listUsuario.get(0).getIdempresa().getIdempresa(),
                    		 vl_listUsuario.get(0).getIdpersona().getIdpersona(),
                    		 token
                    );
                   
                     vl_return.setData(vl_client);
                 } else {
                     vl_return.setMessage("user.invalidPaswword");
                 }
             } else {
                 vl_return.setMessage("user.notFound");
             }
    		
        	
        	return vl_return;
        	
    		
			
    	} catch (Exception err) {
            return ExceptionHandling.get(err);
        }
    	
    }

    
    public EcReturn createUser(CreteUserREQUEST user) {
    	
    	try {
    		
    		EcReturn vl_return = new EcReturn();
    		vl_return.setCorrectProcess(true);
    		
    		
    		if(personaRepository.existsByIdentificacionIgnoreCase(user.getPersona().getIdentificacion())) {
    			
    			vl_return.setCorrectProcess(false);
    			vl_return.setMessage("La persona se encuntra registrada");
    			return vl_return;
    		}
    		
    		 final Persona persona = new Persona();
    		 mapToEntityPersona(user.getPersona(), persona);
		     personaRepository.save(persona).getIdpersona();
		     
		     user.getPersona().setIdpersona(persona.getIdpersona());
		     
		     
		     Cifrador cifrador=new Cifrador();
		     
    		 final UsuarioDTO usuario = new UsuarioDTO();
    		 usuario.setIdusuario((long) 0);
    		 usuario.setUsuario(user.getUsuario());
    		 usuario.setTiempovigenciaclave(2);
    		 usuario.setActivado(true);
    		 usuario.setCaducaclave(false);
    		 usuario.setClave( cifrador.encriptar(user.getClave(), user.getUsuario()) );
    		 usuario.setCodigo("");
    		 usuario.setDescripcion("");
    		 usuario.setEmail(user.getPersona().getEmail());
    		 usuario.setEstado("ACT");
    		 usuario.setFechaactivacion(OffsetDateTime.now().toString());
    		 usuario.setFechamodificacion(OffsetDateTime.now().toString());
    		 usuario.setFecharegistro(OffsetDateTime.now().toString());
    		 usuario.setIdempresa(user.getIdempresa());
    		 usuario.setIdpersona(persona.getIdpersona());
    		 usuario.setIdempresasucursal(user.getPersona().getIdempresasucursal());
    		 usuario.setIdusuariocrea(user.getIdusuario());
    		 usuario.setIdusuariomodifica(user.getIdusuario());
    		 usuario.setIplog(user.getIplog());
    		 
    		 final Usuario usuarioSave = new Usuario();
    	        mapToEntity(usuario, usuarioSave);
    	        usuarioRepository.save(usuarioSave).getIdusuario();
    	     usuario.setIdusuario(usuarioSave.getIdusuario());
    	        
    	        
    	     final RolusuarioDTO usuariorol=new RolusuarioDTO();
    	     usuariorol.setIdrolusuario((long) 0);
    	     usuariorol.setNombre(persona.getNombre());
    	     usuariorol.setDescripcion("USUARIO");
    	     usuariorol.setEstado("ACT");
    	     usuariorol.setIdempresasucursal(persona.getIdempresasucursal());
    	     usuariorol.setFecharegistro(OffsetDateTime.now().toString());
    	     usuariorol.setFechamodificacion(OffsetDateTime.now().toString());
    	     usuariorol.setIdusuariocrea(user.getIdusuario());
    	     usuariorol.setIdusuariomodifica(user.getIdusuario());
    	     usuariorol.setIplog(user.getIplog());
    	     usuariorol.setIdrol(user.getIdrol());
    	     usuariorol.setIdusuario(usuarioSave.getIdusuario());
    	     
    	     final Rolusuario rolusuario = new Rolusuario();
    	     mapToEntityRolUsuario(usuariorol, rolusuario);
    	     rolusuarioRepository.save(rolusuario);
    	     
    	    usuariorol.setIdrolusuario(rolusuario.getIdrolusuario());
    	     
    	     
    	     CreateUserDTO usercreated =new CreateUserDTO();
    	     usercreated.setPersona(user.getPersona());
    	     usercreated.setUsuario(usuario);
    	     usercreated.setRolusuario(usuariorol);
    	     vl_return.setCorrectProcess(true);
    	     vl_return.setMessage("Datos guardados");
    		 vl_return.setData(usercreated);

    		return vl_return;
			
		} catch (Exception err) {
			 return ExceptionHandling.get(err);
		}
    }
    
    
    private UsuarioDTO mapToDTO(final Usuario usuario, final UsuarioDTO usuarioDTO) {
        usuarioDTO.setIdusuario(usuario.getIdusuario());
        usuarioDTO.setUsuario(usuario.getUsuario());
        usuarioDTO.setClave(usuario.getClave());
        usuarioDTO.setDescripcion(usuario.getDescripcion());
        usuarioDTO.setTiempovigenciaclave(usuario.getTiempovigenciaclave());
        usuarioDTO.setCaducaclave(usuario.getCaducaclave());
        usuarioDTO.setActivado(usuario.getActivado());
        usuarioDTO.setFechaactivacion(usuario.getFechaactivacion().toString());
        usuarioDTO.setCodigo(usuario.getCodigo());
        usuarioDTO.setEmail(usuario.getEmail());
        usuarioDTO.setEstado(usuario.getEstado());
        usuarioDTO.setIdempresasucursal(usuario.getIdempresasucursal());
        usuarioDTO.setFecharegistro(usuario.getFecharegistro().toString());
        usuarioDTO.setFechamodificacion(usuario.getFechamodificacion().toString());
        usuarioDTO.setIdusuariocrea(usuario.getIdusuariocrea());
        usuarioDTO.setIdusuariomodifica(usuario.getIdusuariomodifica());
        usuarioDTO.setIplog(usuario.getIplog());
        usuarioDTO.setIdempresa(usuario.getIdempresa() == null ? null : usuario.getIdempresa().getIdempresa());
        usuarioDTO.setIdpersona(usuario.getIdpersona() == null ? null : usuario.getIdpersona().getIdpersona());
        return usuarioDTO;
    }

    private Usuario mapToEntity(final UsuarioDTO usuarioDTO, final Usuario usuario) {
        usuario.setUsuario(usuarioDTO.getUsuario());
        usuario.setClave(usuarioDTO.getClave());
        usuario.setDescripcion(usuarioDTO.getDescripcion());
        usuario.setTiempovigenciaclave(usuarioDTO.getTiempovigenciaclave());
        usuario.setCaducaclave(usuarioDTO.getCaducaclave());
        usuario.setActivado(usuarioDTO.getActivado());
        usuario.setFechaactivacion(OffsetDateTime.parse(usuarioDTO.getFechaactivacion().toString()));
        usuario.setCodigo(usuarioDTO.getCodigo());
        usuario.setEmail(usuarioDTO.getEmail());
        usuario.setEstado(usuarioDTO.getEstado());
        usuario.setIdempresasucursal(usuarioDTO.getIdempresasucursal());
        usuario.setFecharegistro(OffsetDateTime.parse(usuarioDTO.getFecharegistro().toString()));
        usuario.setFechamodificacion(OffsetDateTime.parse(usuarioDTO.getFechamodificacion().toString()));
        usuario.setIdusuariocrea(usuarioDTO.getIdusuariocrea());
        usuario.setIdusuariomodifica(usuarioDTO.getIdusuariomodifica());
        usuario.setIplog(usuarioDTO.getIplog());
        final Empresa idempresa = usuarioDTO.getIdempresa() == null ? null : empresaRepository.findById(usuarioDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        usuario.setIdempresa(idempresa);
        final Persona idpersona = usuarioDTO.getIdpersona() == null ? null : personaRepository.findById(usuarioDTO.getIdpersona())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idpersona not found"));
        usuario.setIdpersona(idpersona);
        return usuario;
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
    
    private Rolusuario mapToEntityRolUsuario(final RolusuarioDTO rolusuarioDTO, final Rolusuario rolusuario) {
        rolusuario.setNombre(rolusuarioDTO.getNombre());
        rolusuario.setDescripcion(rolusuarioDTO.getDescripcion());
        rolusuario.setEstado(rolusuarioDTO.getEstado());
        rolusuario.setIdempresasucursal(rolusuarioDTO.getIdempresasucursal());
        rolusuario.setFecharegistro(OffsetDateTime.parse(rolusuarioDTO.getFecharegistro().toString()));
        rolusuario.setFechamodificacion(OffsetDateTime.parse(rolusuarioDTO.getFechamodificacion().toString()));
        rolusuario.setIdusuariocrea(rolusuarioDTO.getIdusuariocrea());
        rolusuario.setIdusuariomodifica(rolusuarioDTO.getIdusuariomodifica());
        rolusuario.setIplog(rolusuarioDTO.getIplog());
        final Rol idrol = rolusuarioDTO.getIdrol() == null ? null : rolRepository.findById(rolusuarioDTO.getIdrol())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idrol not found"));
        rolusuario.setIdrol(idrol);
        final Usuario idusuario = rolusuarioDTO.getIdusuario() == null ? null : usuarioRepository.findById(rolusuarioDTO.getIdusuario())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idusuario not found"));
        rolusuario.setIdusuario(idusuario);
        return rolusuario;
    }

}
