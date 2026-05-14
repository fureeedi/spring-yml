package com.mycompany.project_yml.repository;

import com.mycompany.project_yml.domain.Cliente;
import com.mycompany.project_yml.domain.TipoDocumento;
import com.mycompany.project_yml.domain.TipoDocumentoEmbedded;
import com.mycompany.project_yml.domain.enumeration.Estado;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.data.mongodb.core.MongoTemplate;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
class ClienteRepositoryTest {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private TipoDocumentoRepository tipoDocumentoRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    void insert(){

        // Elimina las colecciones de cliente en mongo
        mongoTemplate.dropCollection(Cliente.class);
        // Elimina todos los tipos de documentos en mongo
        mongoTemplate.dropCollection(TipoDocumento.class);

        // Inserta tipo de documento
        TipoDocumento tipoDocumentoCedula = tipoDocumentoRepository.insert(
                new TipoDocumento(null, "CC", "Cedula de ciudadania", Estado.ACTIVO)
        );

        // Construyendo dos clientes nuevos con sus datos iniciales - listos para ser insertados en la base de datos
        Cliente cliente = new Cliente(null, "1029880945", "Freddy", "Jose", "Carrillo", "Pumar");
        Cliente cliente2 = new Cliente(null, "1028880846", "Maria", "Fernanda", "López", "Bravo");

        // Verifica que la variable TipoDocumentoCedula exista y tenga un valor - no null
        assertNotNull(tipoDocumentoCedula);

        // Creando objeto resumido del tipo de documento con solo los datos necesarios del TipoDocumentoCedula que ya existian
        // Versión simplificada con solo los dos datos: sigla y nombre del documento
        TipoDocumentoEmbedded tipoDocumentoEmbedded = new TipoDocumentoEmbedded(tipoDocumentoCedula.getSigla(), tipoDocumentoCedula.getNombreDocumento());

        //
        cliente.setTipoDocumentoEmbedded(tipoDocumentoEmbedded);
        cliente2.setTipoDocumentoEmbedded(tipoDocumentoEmbedded);

        // Le dice al repositorio: "toma este cliente e insértalo en la base de datos", y lo que devuelve lo guarda en clienteGuardado.
        Cliente clienteGuardado = clienteRepository.insert(cliente);
        Cliente clienteGuardado2 = clienteRepository.insert(cliente2);

        assertNotNull(clienteGuardado.getId());
        assertNotNull(clienteGuardado2.getId());
        assertNotNull(clienteGuardado.getTipoDocumentoEmbedded());
        assertNotNull(clienteGuardado2.getTipoDocumentoEmbedded());
        assertEquals("CC", clienteGuardado.getTipoDocumentoEmbedded().getSigla());
        assertEquals("CC", clienteGuardado2.getTipoDocumentoEmbedded().getSigla());
        assertEquals(2, clienteRepository.count());

    }

}