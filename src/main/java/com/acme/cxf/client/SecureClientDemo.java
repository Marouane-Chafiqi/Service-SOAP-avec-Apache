package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.security.UTPasswordCallback;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import java.util.HashMap;
import java.util.Map;

public class SecureClientDemo {
  public static HelloService create(String address, String user, String password) {
    JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
    factory.setServiceClass(HelloService.class);
    factory.setAddress(address);
    HelloService port = (HelloService) factory.create();

    Map<String, Object> out = new HashMap<>();
    out.put("action", "UsernameToken");
    out.put("user", user);
    out.put("passwordType", "PasswordText");
    out.put("passwordCallbackRef", new UTPasswordCallback(Map.of(user, password)));
    ClientProxy.getClient(port).getOutInterceptors().add(new WSS4JOutInterceptor(out));
    return port;
  }

  public static void main(String[] args) {
    HelloService port =
        create("http://localhost:8080/services/hello-secure", "student", "secret123");
    System.out.println(port.sayHello("ClientSecurise"));
    System.out.println(port.findPersonById("P-777").getName());
  }
}
