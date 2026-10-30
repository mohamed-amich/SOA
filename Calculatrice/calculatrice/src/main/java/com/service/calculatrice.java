package com.service;
import jakarta.jws.WebService; 

@WebService(endpointInterface = "com.service.ICalculatrice")
public class calculatrice  implements ICalculatrice {
    @Override
    public double somme(double a, double b) {
        return a + b;
    }
    @Override
    public double soustraction(double a, double b) {
        return a - b;
    }
    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }
    @Override
    public double division(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro n'est pas autorisée.");
        }
        return a / b;
    }

}
