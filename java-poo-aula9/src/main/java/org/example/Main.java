package org.example;

public class Main {
    public static void main(String[] args) {
        Pessoa[] pessoa = new Pessoa[2];
        Livro[] livro = new Livro[3];

        pessoa[0] = new Pessoa("Ritinha", 25, "Feminino");
        pessoa[1] = new Pessoa("Zequinha", 22, "Masculino");

        livro[0] = new Livro("Aprendendo Java", "José da Silva", 300, pessoa[0]);
        livro[1] = new Livro("POO para iniciantes", "Pedro Paulo", 500, pessoa[1]);
        livro[2] = new Livro("Java Avançado", "Maria Cândido", 400, pessoa[0]);

        livro[0].abrir();
        livro[0].folhear(100);
        livro[0].avancarPag();
        System.out.println(livro[0].detalhes());
    }
}