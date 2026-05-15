package com.mycompany.project_yml.repository;

import com.mycompany.project_yml.domain.*;
import com.mycompany.project_yml.domain.enumeration.Estado;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
class ProductoRepositoryTest {

    @Autowired
    private FacturaRepository facturaRepository;

    @Autowired
    private TipoDocumentoRepository tipoDocumentoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Test
    void insert() {
        tipoDocumentoRepository.deleteAll();
        clienteRepository.deleteAll();
        facturaRepository.deleteAll();
        productoRepository.deleteAll();

        TipoDocumento tipoDocumentoCedula = tipoDocumentoRepository.insert(
                new TipoDocumento(null, "CC", "Cedula de ciudadania", Estado.ACTIVO)
        );

        Cliente cliente = new Cliente(null, "1029880945", "Freddy", "Jose", "Carrillo", "Pumar");
        Cliente cliente2 = new Cliente(null, "1028880846", "Maria", "Fernanda", "López", "Bravo");

        assertNotNull(tipoDocumentoCedula);

        cliente.setTipoDocumento(tipoDocumentoCedula);
        cliente2.setTipoDocumento(tipoDocumentoCedula);

        Cliente clienteGuardado = clienteRepository.insert(cliente);
        Cliente clienteGuardado2 = clienteRepository.insert(cliente2);

        Factura factura1 = new Factura(null, 1L, 2026, new Date(), 23800.0, 3800, 20000);
        Factura factura2 = new Factura(null, 2L, 2026, new Date(), 23800.0, 3800, 20000);
        Factura factura3 = new Factura(null, 3L, 2026, new Date(), 23800.0, 3800, 20000);
        Factura factura4 = new Factura(null, 4L, 2026, new Date(), 23800.0, 3800, 20000);

        Producto producto1 = new Producto(null, "1234567890987654321", "Coca-Cola", 3000, 100, "http//:example.com/coca-cola.jgp", "Coca-Cola de 250 ml");
        Producto producto2 = new Producto(null, "1234567890987654322", "Coca-Cola", 3000, 100, "http//:example.com/coca-cola.jgp", "Coca-Cola de 250 ml");
        Producto producto3 = new Producto(null, "1234567890987654323", "Coca-Cola", 3000, 100, "http//:example.com/coca-cola.jgp", "Coca-Cola de 250 ml");
        Producto producto4 = new Producto(null, "1234567890987654324", "Coca-Cola", 3000, 100, "http//:example.com/coca-cola.jgp", "Coca-Cola de 250 ml");

        productoRepository.insert(producto1);
        productoRepository.insert(producto2);
        productoRepository.insert(producto3);
        productoRepository.insert(producto4);

        factura1.getProductos().add(new ProductoEmbedded(producto1.getSerial(), producto1.getNombreProducto(), producto1.getPrecio(), 10));
        factura2.getProductos().add(new ProductoEmbedded(producto2.getSerial(), producto2.getNombreProducto(), producto2.getPrecio(), 50));
        factura3.getProductos().add(new ProductoEmbedded(producto3.getSerial(), producto3.getNombreProducto(), producto3.getPrecio(), 30));
        factura4.getProductos().add(new ProductoEmbedded(producto4.getSerial(), producto4.getNombreProducto(), producto4.getPrecio(), 40));

        producto1.setCantidadStock(producto1.getCantidadStock() - 10);
        producto2.setCantidadStock(producto2.getCantidadStock() - 50);
        producto3.setCantidadStock(producto3.getCantidadStock() - 30);
        producto4.setCantidadStock(producto4.getCantidadStock() - 40);

        productoRepository.save(producto1);
        productoRepository.save(producto2);
        productoRepository.save(producto3);
        productoRepository.save(producto4);

        facturaRepository.insert(factura1);
        facturaRepository.insert(factura2);
        facturaRepository.insert(factura3);
        facturaRepository.insert(factura4);

        clienteGuardado.getFacturaSet().add(factura1);
        clienteGuardado.getFacturaSet().add(factura2);
        clienteGuardado.getFacturaSet().add(factura3);
        clienteGuardado.getFacturaSet().add(factura4);

        clienteRepository.save(clienteGuardado);

    }
}