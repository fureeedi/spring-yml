package com.mycompany.project_yml.repository;

import com.mycompany.project_yml.domain.Cliente;
import com.mycompany.project_yml.domain.Cuenta;
import com.mycompany.project_yml.domain.TipoDocumento;
import com.mycompany.project_yml.domain.TipoDocumentoEmbedded;
import com.mycompany.project_yml.domain.enumeration.Estado;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.data.mongodb.core.MongoTemplate;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
class CuentaRepositoryTest {

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private TipoDocumentoRepository tipoDocumentoRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    void insert(){
        // Elimina todos los clientes y cuentas en mongo
        clienteRepository.deleteAll();
        cuentaRepository.deleteAll();

        // Elimina todos los tipos de documentos en mongo
        tipoDocumentoRepository.deleteAll();

        // Inserta tipo de documento
        TipoDocumento tipoDocumentoCedula = tipoDocumentoRepository.insert(
                new TipoDocumento(null, "CC", "Cedula de ciudadania", Estado.ACTIVO)
        );

        // Verifica que la variable TipoDocumentoCedula exista y tenga un valor - no null
        assertNotNull(tipoDocumentoCedula);

        // Construyendo dos clientes nuevos con sus datos iniciales - listos para ser insertados en la base de datos
        Cliente cliente = new Cliente(null, "1029880945", "Freddy", "Jose", "Carrillo", "Pumar");
        Cliente cliente2 = new Cliente(null, "1028880846", "Maria", "Fernanda", "López", "Bravo");

        // Creando objeto resumido del tipo de documento con solo los datos necesarios del TipoDocumentoCedula que ya existian
        // Versión simplificada con solo los dos datos: sigla y nombre del documento
        TipoDocumentoEmbedded tipoDocumentoEmbedded = new TipoDocumentoEmbedded(tipoDocumentoCedula.getSigla(), tipoDocumentoCedula.getNombreDocumento());

        // Le está diciendo a los objetos cliente: "tu tipo de documento es cédula".
        cliente.setTipoDocumentoEmbedded(tipoDocumentoEmbedded); // Freddy tiene CC
        cliente2.setTipoDocumentoEmbedded(tipoDocumentoEmbedded); // Maria tiene CC

        // Insertar los dos clientes construidos en la base de datos con su ID
        Cliente clienteGuardado = clienteRepository.insert(cliente);
        Cliente clienteGuardado2 = clienteRepository.insert(cliente2);

        // Construyendo dos cuentas nuevas con sus datos iniciales - listos para ser insertados en la base de datos
        Cuenta cuenta01 = new Cuenta(null, "Cuenta de facebook", Estado.ACTIVO);
        Cuenta cuenta02 = new Cuenta(null, "Cuenta de X", Estado.ACTIVO);

        // Asignando un cliente a cada cuenta
        cuenta01.setCliente(clienteGuardado); // La cuenta de Facebook es de Freddy
        cuenta02.setCliente(clienteGuardado2); // La cuenta de X es de Maria

        // Guardando las dos cuentas en la base de datos, ahora que ya tienen toda su información completa
        cuentaRepository.insert(cuenta01);
        cuentaRepository.insert(cuenta02);

    }
}