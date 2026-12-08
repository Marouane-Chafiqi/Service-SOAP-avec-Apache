package com.acme.cxf;

/** Lance les deux endpoints sur le port 8080. */
public class MainServer {
  public static void main(String[] args) throws InterruptedException {
    Server.publish("http://localhost:8080/services/hello");
    SecureServer.publish("http://localhost:8080/services/hello-secure");
    System.out.println("Serveur pret. Ctrl+C pour arreter.");
    Thread.currentThread().join();
  }
}
