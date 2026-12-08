package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.security.UTPasswordCallback;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import java.util.HashMap;
import java.util.Map;

public class SecureServer {
  public static org.apache.cxf.endpoint.Server publish(String address) {
    Map<String, Object> inProps = new HashMap<>();
    inProps.put("action", "UsernameToken");
    inProps.put("passwordType", "PasswordText");
    inProps.put("passwordCallbackRef", new UTPasswordCallback(Map.of("student", "secret123")));

    JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
    factory.setServiceClass(HelloServiceImpl.class);
    factory.setServiceBean(new HelloServiceImpl());
    factory.setAddress(address);
    factory.getInInterceptors().add(new WSS4JInInterceptor(inProps));
    org.apache.cxf.endpoint.Server server = factory.create();
    System.out.println("Secure WSDL: " + address + "?wsdl");
    return server;
  }

  public static void main(String[] args) throws InterruptedException {
    publish("http://localhost:8080/services/hello-secure");
    Thread.currentThread().join();
  }
}
