package com.example;

public class Caneta {
    // Visibilidade dos atributos
    public String modelo;
    public String cor;
    private double ponta;
    protected int carga;
    private boolean tampada;

    // Construtor
    public Caneta(String modelo, String cor, double ponta, int carga, boolean tampada) {
        this.modelo = modelo;
        this.cor = cor;
        this.ponta = ponta;
        this.carga = carga;
        this.tampada = tampada;
    }

    // Getters
    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public double getPonta() {
        return ponta;
    }

    public int getCarga() {
        return carga;
    }

    public boolean getTampada() {
        return tampada;
    }

    // Setters
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setPonta(double ponta) {
        this.ponta = ponta;
    }

    public void setCarga(int carga) {
        this.carga = carga;
    }

    public void setTampada(boolean tampada) {
        this.tampada = tampada;
    }

    // Métodos
    public void status() {
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Uma caneta " + this.getCor());
        System.out.println("Ponta: " + this.getPonta());
        System.out.println("Carga: " + this.getCarga() + "%");
        System.out.println("Está tampada? " + this.getTampada());
    }

    public void rabiscar() {
        if (this.tampada == true) {
            System.out.println("ERRO! Não posso rabiscar!");
        } else {
            System.out.println("Estou rabiscando!");
        }
    }

    public void tampar() {
        this.tampada = true;
    }

    protected  void destampar() {
        this.tampada = false;
    }
}
