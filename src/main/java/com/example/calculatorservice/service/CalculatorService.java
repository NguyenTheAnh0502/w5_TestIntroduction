package com.example.calculatorservice.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public int add(int a, int b){
        return (a + b);
    }

    public int sub(int a, int b){
        return (a - b);
    }

    public int multi(int a, int b){
        return (a * b);
    }

    public float divide(float a, float b){
        if (b == 0.0){
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
