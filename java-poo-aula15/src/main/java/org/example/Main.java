package org.example;

public class Main {
    public static void main(String[] args) {
        Video v[] = new Video[3];
        v[0] = new Video("Aula 1 de POO");
        v[1] = new Video("Aula 2 de POO");
        v[2] = new Video("Aula 3 de POO");

        Gafanhoto g[] = new Gafanhoto[2];
        g[0] = new Gafanhoto("Zequinha", 20, "M", "zequinha");
        g[1] = new Gafanhoto("Ritinha", 21, "F", "ritinha");

        Visualizacao vid[] = new Visualizacao[6];
        vid[0] = new Visualizacao(g[0], v[0]); // Zequinha assiste Aula 1
        vid[0].avaliar();
        System.out.println(vid[0].toString());

        vid[1] = new Visualizacao(g[0], v[1]); // Zequinha assiste Aula 2
        vid[1].avaliar(80.0);
        System.out.println(vid[1].toString());

        vid[2] = new Visualizacao(g[0], v[2]);
        vid[3] = new Visualizacao(g[1], v[0]);
        vid[4] = new Visualizacao(g[1], v[1]);
        vid[5] = new Visualizacao(g[1], v[2]);


//        System.out.println("====================================");
//        System.out.println(v[0].toString());
//        System.out.println(v[1].toString());
//        System.out.println(v[2].toString());
//
//        System.out.println("====================================");
//        System.out.println(g[0].toString());
//        System.out.println(g[1].toString());
    }
}