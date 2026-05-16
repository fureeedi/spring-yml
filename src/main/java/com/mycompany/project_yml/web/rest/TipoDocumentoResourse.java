package com.mycompany.project_yml.web.rest;

import com.mycompany.project_yml.domain.TipoDocumento;
import com.mycompany.project_yml.repository.TipoDocumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TipoDocumentoResourse {

    private final TipoDocumentoRepository tipoDocumentoRepository;

    public TipoDocumentoResourse(TipoDocumentoRepository tipoDocumentoRepository) {
        this.tipoDocumentoRepository = tipoDocumentoRepository;
    }

    // POST /api/tipo-documentos
    @PostMapping("/tipo-documentos")
    public String createDocumentType(@RequestBody TipoDocumento documentType) {
        System.out.println("Se crea: "+documentType.toString());
        return "CREATE DOCUMENT TYPE";
    }

    // PUT /api/tipo-documentos
    @PutMapping("/tipo-documentos")
    public String updateDocumentType(@RequestBody TipoDocumento documentType) {
        System.out.println("Se actualiza: "+documentType.toString());
        return "CREATE DOCUMENT TYPE";
    }

    // GET /api/tipo-documentos
    @GetMapping("/tipo-documentos")
    public ResponseEntity<List<TipoDocumento>> getDocumentsTypes(){
        List<TipoDocumento> tipoDocumentos = tipoDocumentoRepository.findAll();
        return ResponseEntity.ok().body(tipoDocumentos);
    }

    // GET /api/tipo-documentos/{id}
    @GetMapping("/tipo-documentos/{id}")
    public String getTipoDocumentoById(@PathVariable("id") Long id){
        return "GET DOCUMENT TYPE BY ID: " + id;
    }

    // DELETE /api/tipo-documentos/{id}
    @DeleteMapping("/tipo-documentos/{id}")
    public String deleteTipoDocumento(@PathVariable("id") Long id){
        return "DELETE DOCUMENT TYPE BY ID: " + id;
    }

}
