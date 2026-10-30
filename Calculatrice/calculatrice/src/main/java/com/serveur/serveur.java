package com.serveur;

import jakarta.xml.ws.Endpoint;
import com.service.calculatrice;

public class serveur {

 public static void main(String[] args) {
    String url = "http://localhost:8555/ws/calculatrice";
     Endpoint.publish(url, new calculatrice());
     System.out.println("Service SOAP publié à : " + url);

 }
 }

