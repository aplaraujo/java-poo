package com.example;

import com.example.entidade.ContaBanco;

public class Main {
    public static void main(String[] args) {
        ContaBanco p1 = new ContaBanco();
        p1.setNumConta(1111);
        p1.setDono("Jubileu");
        p1.abrirConta("CC");
        p1.sacar(50.0);
        p1.fecharConta();
        p1.estadoAtual();
    }
}