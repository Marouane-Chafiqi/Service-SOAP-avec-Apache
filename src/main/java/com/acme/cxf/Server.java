package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

public class Server {
  public static org.apache.cxf.endpoint.Server publish(String address) {
    JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
    factory.setServiceClass(HelloServiceImpl.class);
    factory.setServiceBean(new HelloServiceImpl());
    factory.setAddress(address);
    org.apache.cxf.endpoint.Server server = factory.create();
    System.out.println("WSDL: " + address + "?wsdl");
    return server;
  }

  public static void main(String[] args) throws InterruptedException {
    publish("http://localhost:8080/services/hello");
    Thread.currentThread().join();
  }
}
