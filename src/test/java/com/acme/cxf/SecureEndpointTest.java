package com.acme.cxf;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.client.SecureClientDemo;
import jakarta.xml.ws.soap.SOAPFaultException;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SecureEndpointTest {
  private static final String URL = "http://localhost:18080/services/hello-secure";
  private static org.apache.cxf.endpoint.Server server;

  @BeforeAll
  static void start() { server = SecureServer.publish(URL); }

  @AfterAll
  static void stop() { server.destroy(); }

  @Test
  void succesAvecToken() {
    HelloService port = SecureClientDemo.create(URL, "student", "secret123");
    assertEquals("Bonjour, Karim", port.sayHello("Karim"));
  }

  @Test
  void refusSansToken() {
    JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
    factory.setServiceClass(HelloService.class);
    factory.setAddress(URL);
    HelloService port = (HelloService) factory.create();
    assertThrows(SOAPFaultException.class, () -> port.sayHello("Karim"));
  }
}
