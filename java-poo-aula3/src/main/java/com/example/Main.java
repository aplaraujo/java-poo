package com.example;

public class Main {
    public static void main(String[] args) {
        Caneta c1 = new Caneta();
        c1.modelo = "BIC Cristal";
        c1.cor = "Azul";
        // c1.ponta = 0.5; // Acesso privado
        c1.carga = 80; // Acesso protegido, porém como está dentro de uma classe que está executando a instância da classe Caneta, esse atributo vai ser impresso normalmente
        // c1.tampada = true; // Acesso privado
        c1.destampar();
        c1.status();
        c1.rabiscar();
    }
}