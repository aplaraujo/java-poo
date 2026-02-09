package org.example;

public abstract class Pessoa {
    protected String name;
    protected int idade;
    protected String genero;
    protected double experiencia;

    public Pessoa(String name, int idade, String genero) {
        this.name = name;
        this.idade = idade;
        this.genero = genero;
        this.experiencia = 0.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(double experiencia) {
        this.experiencia = experiencia;
    }

    protected void ganharExperiencia() {}

    @Override
    public String toString() {
        return "Pessoa{" +
                "name='" + name + '\'' +
                ", idade=" + idade +
                ", genero='" + genero + '\'' +
                ", experiencia=" + experiencia +
                '}';
    }
}
