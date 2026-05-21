package com.mycompany.project_yml.web.rest;

import com.mycompany.project_yml.domain.TipoDocumento;
import com.mycompany.project_yml.repository.TipoDocumentoRepository;
import com.mycompany.project_yml.repository.service.TipoDocumentoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class TipoDocumentoResourse {

    private final TipoDocumentoRepository tipoDocumentoRepository;

    private final TipoDocumentoService tipoDocumentoService;

    private static final Logger LOG = LoggerFactory.getLogger(TipoDocumentoResourse.class);

    public TipoDocumentoResourse(TipoDocumentoRepository tipoDocumentoRepository, TipoDocumentoService tipoDocumentoService) {
        this.tipoDocumentoRepository = tipoDocumentoRepository;
        this.tipoDocumentoService = tipoDocumentoService;
    }

    // POST /api/document-types - CREA TIPO DE DOCUMENTO
    @PostMapping("/tipo-documentos") // endpoint to create a new document type
    public ResponseEntity<TipoDocumento> createTipoDocumento(@RequestBody TipoDocumento tipoDocumento) throws URISyntaxException {
        LOG.debug("se crea: {}", tipoDocumento);
        if (tipoDocumento.getId() != null) {
            return ResponseEntity.badRequest().build();
        } else {
            TipoDocumento tipoDocumentoSaved = tipoDocumentoService.save(tipoDocumento);
            return ResponseEntity.created(new URI("api/tipo-documentos/" + tipoDocumentoSaved.getId())).body(tipoDocumentoSaved);
        }
    }

    // PUT /api/document-types - ACTUALIZA TIPO DE DOCUMENTO POR ID
    @PutMapping("/tipo-documentos/{id}")// endpoint to update an existing document type
    public ResponseEntity<TipoDocumento> updateTipoDocumento(
            @PathVariable(value = "id", required = false) final String id,
            @RequestBody TipoDocumento tipoDocumento) {
        LOG.debug("se actualiza: {}", tipoDocumento);
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        if (!tipoDocumento.getId().equals(id)) {
            return ResponseEntity.badRequest().build();
        }
        Optional<TipoDocumento> tipoDocumentoUpdated = tipoDocumentoRepository.findById(id);
        if (tipoDocumentoUpdated.isPresent()) {
            TipoDocumento tipoDocumentoSaved = tipoDocumentoRepository.save(tipoDocumento);
            return ResponseEntity.ok().body(tipoDocumentoSaved);
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    // GET /api/document-types - BUSCA TODOS LOS TIPOS DE DOCUMENTOS
    @GetMapping("/tipo-documentos") // endpoint to get all document types
    public ResponseEntity<List<TipoDocumento>> getTipoDocumento() {
        LOG.debug("se busca: {}");
        List<TipoDocumento> tipoDocumentos = tipoDocumentoRepository.findAll();
        return ResponseEntity.ok().body(tipoDocumentos);
    }

    // GET /api/document-types/{id} - BUSCA TIPO DE DOCUMENTO POR ID
    @GetMapping("/tipo-documentos/{id}") // endpoint to get a document type by id
    public ResponseEntity<TipoDocumento> getTipoDocumentoById(@PathVariable("id") String id) {
        LOG.debug("se busca por id: {}", id);
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }else {
            Optional<TipoDocumento> tipoDocumento = tipoDocumentoRepository.findById(id);
            return tipoDocumento.map(documento -> ResponseEntity.ok().body(documento)).orElseGet(() -> ResponseEntity.badRequest().build());
        }
    }

    // DELETE /api/document-types/{id} - ELEMINA TIPO DE DOCUMENTO POR ID
    @DeleteMapping("/tipo-documentos/{id}") // endpoint to delete a document type by id
    public ResponseEntity<Void> deleteTipoDocumento(@PathVariable("id") String id) {
        LOG.debug("se borro el id: {}", id);
        tipoDocumentoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}