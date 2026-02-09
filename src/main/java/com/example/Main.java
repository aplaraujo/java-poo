package com.example;

public class Main {
    public static void main(String[] args) {
        // Criação da instância
        Caneta c1 = new Caneta();
        // Chamada dos atributos
        c1.modelo = "BIC Cristal";
        c1.cor = "Azul";
        c1.ponta = 0.5;
        c1.carga = 90;

        // Chamada do método
        // c1.tampar();
        c1.destampar();
        c1.status();
        c1.rabiscar();

        System.out.println("------------------------");

        Caneta c2 = new Caneta();
        c2.modelo = "BIC Cristal Ultra Fine";
        c2.cor = "Vermelha";
        c2.ponta = 0.5;
        c2.carga = 100;
        c2.tampar();
        c2.status();
        c2.rabiscar();
    }
}