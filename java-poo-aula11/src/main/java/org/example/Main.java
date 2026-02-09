package org.example;

public class Main {
    public static void main(String[] args) {
        // Pessoa p1 = new Pessoa();
//        Visitante v1 = new Visitante();
//        v1.setNome("Joãozinho");
//        v1.setIdade(20);
//        v1.setGenero("Masculino");
//        System.out.println(v1.toString());

//        Aluno a1 = new Aluno();
//        a1.setNome("Zequinha");
//        a1.setMatricula(1111);
//        a1.setIdade(16);
//        a1.setGenero("Masculino");
//        System.out.println(a1.toString());
//        a1.pagarMensalidade();

//        Bolsista b1 = new Bolsista();
//        b1.setNome("Mariazinha");
//        b1.setMatricula(2222);
//        b1.setIdade(16);
//        b1.setGenero("Feminino");
//        b1.setBolsa(25.5);
//        System.out.println(b1.toString());
//        b1.pagarMensalidade();

        Professor p1 = new Professor();
        p1.setNome("Cláudio");
        p1.setEspecialidade("Matemática");
        p1.setSalario(3000.00);
        p1.setGenero("Masculino");
        p1.receberAumento(300.00);
        System.out.println(p1.getSalario());
        System.out.println(p1.toString());


    }
}