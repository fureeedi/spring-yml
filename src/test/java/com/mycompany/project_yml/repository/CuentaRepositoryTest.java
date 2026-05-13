package com.mycompany.project_yml.repository;

import com.mycompany.project_yml.domain.Cliente;
import com.mycompany.project_yml.domain.Cuenta;
import com.mycompany.project_yml.domain.TipoDocumento;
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
        // Elimina las colecciones de cliente y cuenta en mongo
        mongoTemplate.dropCollection(Cliente.class);
        mongoTemplate.dropCollection(Cuenta.class);

        // Elimina todos los tipos de documentos en mongo
        tipoDocumentoRepository.deleteAll();

        // Inserta tipo de documento
        TipoDocumento tipoDocumentoCedula = tipoDocumentoRepository.insert(
                new TipoDocumento(null, "CC", "Cedula de ciudadania", Estado.ACTIVO)
        );

        // Verifica que la variable TipoDocumentoCedula exista y tenga un valor - no null
        assertNotNull(tipoDocumentoCedula);

        // Insertar clientes
        Cliente cliente = new Cliente(null, "1029880945", "Freddy", "Jose", "Carrillo", "Pumar");
        Cliente cliente2 = new Cliente(null, "1028880846", "Maria", "Fernanda", "López", "Bravo");


        // Le está diciendo a los objetos cliente: "tu tipo de documento es cédula".
        cliente.setTipoDocumento(tipoDocumentoCedula);
        cliente2.setTipoDocumento(tipoDocumentoCedula);


        // Insertar los dos clientes en la base de datos
        Cliente clienteGuardado = clienteRepository.insert(cliente);
        Cliente clienteGuardado2 = clienteRepository.insert(cliente2);

        // Insertar las cuentas en la
        Cuenta cuenta01 = new Cuenta(null, "Cuenta de facebook", Estado.ACTIVO);
        Cuenta cuenta02 = new Cuenta(null, "Cuenta de X", Estado.ACTIVO);

        //
        cuenta01.setCliente(clienteGuardado);
        cuenta02.setCliente(clienteGuardado2);

        //
        cuentaRepository.insert(cuenta01);
        cuentaRepository.insert(cuenta02);

    }
}