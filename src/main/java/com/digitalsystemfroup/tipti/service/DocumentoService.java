package com.digitalsystemfroup.tipti.service;

import com.digitalsystemfroup.tipti.domain.Documento;
import com.digitalsystemfroup.tipti.model.DocumentoDTO;
import com.digitalsystemfroup.tipti.repos.DocumentoRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class DocumentoService {

    private final DocumentoRepository documentoRepository;

    public DocumentoService(final DocumentoRepository documentoRepository) {
        this.documentoRepository = documentoRepository;
    }

    public List<DocumentoDTO> findAll() {
        return documentoRepository.findAll(Sort.by("iddocumento"))
                .stream()
                .map(documento -> mapToDTO(documento, new DocumentoDTO()))
                .collect(Collectors.toList());
    }

    public DocumentoDTO get(final Long iddocumento) {
        return documentoRepository.findById(iddocumento)
                .map(documento -> mapToDTO(documento, new DocumentoDTO()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long create(final DocumentoDTO documentoDTO) {
        final Documento documento = new Documento();
        mapToEntity(documentoDTO, documento);
        return documentoRepository.save(documento).getIddocumento();
    }

    public void update(final Long iddocumento, final DocumentoDTO documentoDTO) {
        final Documento documento = documentoRepository.findById(iddocumento)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mapToEntity(documentoDTO, documento);
        documentoRepository.save(documento);
    }

    public void delete(final Long iddocumento) {
        documentoRepository.deleteById(iddocumento);
    }

    private DocumentoDTO mapToDTO(final Documento documento, final DocumentoDTO documentoDTO) {
        documentoDTO.setIddocumento(documento.getIddocumento());
        documentoDTO.setValorid(documento.getValorid());
        documentoDTO.setNombre(documento.getNombre());
        documentoDTO.setRuta(documento.getRuta());
        documentoDTO.setFormato(documento.getFormato());
        documentoDTO.setContenido(documento.getContenido());
        documentoDTO.setEstado(documento.getEstado());
        documentoDTO.setIdempresasucursal(documento.getIdempresasucursal());
        documentoDTO.setFecharegistro(documento.getFecharegistro().toString());
        documentoDTO.setFechamodificacion(documento.getFechamodificacion().toString());
        documentoDTO.setIdusuariocrea(documento.getIdusuariocrea());
        documentoDTO.setIdusuariomodifica(documento.getIdusuariomodifica());
        documentoDTO.setIplog(documento.getIplog());
        documentoDTO.setSubcarpeta(documento.getSubcarpeta());
        return documentoDTO;
    }

    private Documento mapToEntity(final DocumentoDTO documentoDTO, final Documento documento) {
        documento.setValorid(documentoDTO.getValorid());
        documento.setNombre(documentoDTO.getNombre());
        documento.setRuta(documentoDTO.getRuta());
        documento.setFormato(documentoDTO.getFormato());
        documento.setContenido(documentoDTO.getContenido());
        documento.setEstado(documentoDTO.getEstado());
        documento.setIdempresasucursal(documentoDTO.getIdempresasucursal());
        documento.setFecharegistro(OffsetDateTime.parse(documentoDTO.getFecharegistro().toString()));
        documento.setFechamodificacion(OffsetDateTime.parse(documentoDTO.getFechamodificacion().toString()));
        documento.setIdusuariocrea(documentoDTO.getIdusuariocrea());
        documento.setIdusuariomodifica(documentoDTO.getIdusuariomodifica());
        documento.setIplog(documentoDTO.getIplog());
        documento.setSubcarpeta(documentoDTO.getSubcarpeta());
        return documento;
    }

}
