package org.example;

public class Main {
    public static void main(String[] args) {
        Mamifero m = new Mamifero();
        Peixe p = new Peixe();
        Ave a = new Ave();

        Canguru c = new Canguru();
        Cachorro k = new Cachorro();
        Cobra j = new Cobra();
        Tartaruga t = new Tartaruga();
        GoldFish g = new GoldFish();
        Arara ar = new Arara();

        c.setPeso(55.30);
        c.setIdade(3);
        c.setMembros(4);
        c.locomover();
        c.alimentar();
        c.emitirSom();
        c.usarBolsa();

        System.out.println("---------------------------------");
        k.setPeso(3.94);
        k.setIdade(5);
        k.setMembros(4);
        k.locomover();
        k.alimentar();
        k.emitirSom();
        k.abanarRabo();
        k.enterrarOsso();

        System.out.println("---------------------------------");
        j.setPeso(5.00);
        j.setIdade(1);
        j.setMembros(0);
        j.locomover();
        j.alimentar();
        j.emitirSom();

        System.out.println("---------------------------------");
        t.setPeso(10.0);
        t.setIdade(5);
        t.setMembros(4);
        t.locomover();
        t.alimentar();
        t.emitirSom();

//        m.setPeso(85.3);
//        m.setIdade(2);
//        m.setMembros(4);
//        m.locomover();
//        m.alimentar();
//        m.emitirSom();
//
//        System.out.println("---------------------------------");
//        p.setPeso(0.35);
//        p.setIdade(1);
//        p.setMembros(0);
//        p.locomover();
//        p.alimentar();
//        p.emitirSom();
//
//        System.out.println("---------------------------------");
//        a.setPeso(0.89);
//        a.setIdade(2);
//        a.setMembros(2);
//        a.locomover();
//        a.alimentar();
//        a.emitirSom();
//        a.fazerNinho();
    }
}