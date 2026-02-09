package com.example;

public class Main {
    public static void main(String[] args) {
        Caneta c1 = new Caneta("BIC Cristal", "Azul", 0.5, 80, false);
        // c1.setModelo("BIC Cristal");
        // c1.setCor("Azul");
        // c1.setPonta(0.5);
        // c1.setCarga(80);
        // c1.setTampada(false);

        c1.status();
    }
}