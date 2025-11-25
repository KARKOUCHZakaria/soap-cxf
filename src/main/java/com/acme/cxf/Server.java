package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import jakarta.xml.ws.Endpoint;

public class Server {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello";

        // Publication du service avec Endpoint (API standard JAX-WS)
        HelloServiceImpl implementor = new HelloServiceImpl();
        Endpoint.publish(address, implementor);

        System.out.println("✅ Service SOAP publié à : " + address);
        System.out.println("🌐 WSDL disponible à : " + address + "?wsdl");
    }
}
