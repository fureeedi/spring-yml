package com.mycompany.project_yml.repository;

import com.mycompany.project_yml.domain.Cliente;
import com.mycompany.project_yml.domain.TipoDocumento;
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
        tipoDocumentoRepository.deleteAll();

        // Inserta tipo de documento
        TipoDocumento tipoDocumentoCedula = tipoDocumentoRepository.insert(
                new TipoDocumento(null, "CC", "Cedula de ciudadania", Estado.ACTIVO)
        );

        // Insertar clientes
        Cliente cliente = new Cliente(null, "1029880945", "Freddy", "Jose", "Carrillo", "Pumar");
        Cliente cliente2 = new Cliente(null, "1028880846", "Maria", "Fernanda", "López", "Bravo");

        // Verifica que la variable TipoDocumentoCedula exista y tenga un valor - no null
        assertNotNull(tipoDocumentoCedula);

        // Le está diciendo al objeto cliente: "tu tipo de documento es cédula".
        cliente.setTipoDocumento(tipoDocumentoCedula);

        // Le está diciendo al objeto cliente2: "tu tipo de documento es cédula".
        cliente2.setTipoDocumento(tipoDocumentoCedula);

        // Le dice al repositorio: "toma este cliente e insértalo en la base de datos", y lo que devuelve lo guarda en clienteGuardado.
        Cliente clienteGuardado = clienteRepository.insert(cliente);
        Cliente clienteGuardado2 = clienteRepository.insert(cliente2);

        assertNotNull(clienteGuardado.getId());
        assertNotNull(clienteGuardado2.getId());
        assertNotNull(clienteGuardado.getTipoDocumento());
        assertNotNull(clienteGuardado2.getTipoDocumento());
        assertEquals("CC", clienteGuardado.getTipoDocumento().getSigla());
        assertEquals("CC", clienteGuardado2.getTipoDocumento().getSigla());
        assertEquals(2, clienteRepository.count());

    }

}