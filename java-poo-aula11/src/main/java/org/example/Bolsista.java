package org.example;

// Herança para diferença com sobreposição de método
public class Bolsista extends Aluno {
    private double bolsa;

    public double getBolsa() {
        return bolsa;
    }

    public void setBolsa(double bolsa) {
        this.bolsa = bolsa;
    }

    // Herdando o método da classe Pessoa, que está sendo herdado pela classe Aluno
    public void renovarBolsa() {
        System.out.println("Renovando bolsa do(a) aluno(a) " + this.getNome());
    }

    @Override
    public void pagarMensalidade() {
        System.out.println(this.getNome() + " é bolsista! Pagamento facilitado!");
    }
}
