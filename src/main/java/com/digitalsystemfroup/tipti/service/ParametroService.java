package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Parametro;
import com.digitalsystemfroup.tipti.model.ParametroDTO;
import com.digitalsystemfroup.tipti.repos.EmpresaRepository;
import com.digitalsystemfroup.tipti.repos.ParametroRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ParametroService {

    private final ParametroRepository parametroRepository;
    private final EmpresaRepository empresaRepository;

    public ParametroService(final ParametroRepository parametroRepository,
            final EmpresaRepository empresaRepository) {
        this.parametroRepository = parametroRepository;
        this.empresaRepository = empresaRepository;
    }

    public List<ParametroDTO> findAll() {
        return parametroRepository.findAll(Sort.by("idparametro"))
                .stream()
                .map(parametro -> mapToDTO(parametro, new ParametroDTO()))
                .collect(Collectors.toList());
    }

    public ParametroDTO get(final Long idparametro) {
        return parametroRepository.findById(idparametro)
                .map(parametro -> mapToDTO(parametro, new ParametroDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final ParametroDTO parametroDTO) {
        final Parametro parametro = new Parametro();
        mapToEntity(parametroDTO, parametro);
        return parametroRepository.save(parametro).getIdparametro();
    }

    public void update(final Long idparametro, final ParametroDTO parametroDTO) {
        final Parametro parametro = parametroRepository.findById(idparametro)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(parametroDTO, parametro);
        parametroRepository.save(parametro);
    }

    public void delete(final Long idparametro) {
        parametroRepository.deleteById(idparametro);
    }

    private ParametroDTO mapToDTO(final Parametro parametro, final ParametroDTO parametroDTO) {
        parametroDTO.setIdparametro(parametro.getIdparametro());
        parametroDTO.setCodigo(parametro.getCodigo());
        parametroDTO.setValor(parametro.getValor());
        parametroDTO.setVisible(parametro.getVisible());
        parametroDTO.setTipodato(parametro.getTipodato());
        parametroDTO.setEstado(parametro.getEstado());
        parametroDTO.setIdempresasucursal(parametro.getIdempresasucursal());
        parametroDTO.setFecharegistro(parametro.getFecharegistro().toString());
        parametroDTO.setFechamodificacion(parametro.getFechamodificacion().toString());
        parametroDTO.setIdusuariocrea(parametro.getIdusuariocrea());
        parametroDTO.setIdusuariomodifica(parametro.getIdusuariomodifica());
        parametroDTO.setIplog(parametro.getIplog());
        parametroDTO.setIdempresa(parametro.getIdempresa() == null ? null : parametro.getIdempresa().getIdempresa());
        return parametroDTO;
    }

    private Parametro mapToEntity(final ParametroDTO parametroDTO, final Parametro parametro) {
        parametro.setCodigo(parametroDTO.getCodigo());
        parametro.setValor(parametroDTO.getValor());
        parametro.setVisible(parametroDTO.getVisible());
        parametro.setTipodato(parametroDTO.getTipodato());
        parametro.setEstado(parametroDTO.getEstado());
        parametro.setIdempresasucursal(parametroDTO.getIdempresasucursal());
        parametro.setFecharegistro(OffsetDateTime.parse(parametroDTO.getFecharegistro().toString()));
        parametro.setFechamodificacion(OffsetDateTime.parse(parametroDTO.getFechamodificacion().toString()));
        parametro.setIdusuariocrea(parametroDTO.getIdusuariocrea());
        parametro.setIdusuariomodifica(parametroDTO.getIdusuariomodifica());
        parametro.setIplog(parametroDTO.getIplog());
        final Empresa idempresa = parametroDTO.getIdempresa() == null ? null : empresaRepository.findById(parametroDTO.getIdempresa())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "idempresa not found"));
        parametro.setIdempresa(idempresa);
        return parametro;
    }

}
