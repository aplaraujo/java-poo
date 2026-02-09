package com.example.entidade;

public class ContaBanco {
    // Atributos
    public int numConta;
    protected String tipo;
    private String dono;
    private double saldo;
    private boolean status;

    // Métodos especiais
    public ContaBanco() {
        this.saldo = 0.0;
        this.status = false;
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // Métodos personalizados
    public void abrirConta(String t) {
        this.setTipo(t);
        this.setStatus(true);
        
        if ("CC".equals(t)) {
            this.setSaldo(50.0);
        }

        if ("CP".equals(t)) {
            this.setSaldo(150.0);
        }
        System.out.println("Conta aberta com sucesso!");
    }

    public void fecharConta() {
        if (this.getSaldo() > 0) {
            System.out.println("Conta com dinheiro");
        } else {
            if (this.getSaldo() < 0) {
                System.out.println("Conta com débito");
            } else {
                this.setStatus(false);
                System.out.println("Conta fechada com sucesso!");
            }
        }
    }

    public void depositar(double v) {
        if (this.isStatus()) {
            this.setSaldo(this.getSaldo() + v);
        } else {
            System.out.println("Impossível depositar!");
        }
    }

    public void sacar(double v) {
        if (this.status) {
            if (this.saldo >= v) {
                this.setSaldo(this.getSaldo() - v);
            } else {
                System.out.println("Saldo insuficiente!");
            }
        } else {
            System.out.println("Impossível sacar!");
        }
    }

    public void pagarMensal() {
        double v = 0.0;

        if ("CC".equals(this.tipo)) {
            v = 12.0;
        }

        if ("CP".equals(this.tipo)) {
            v = 20.0;
        }

        if (this.isStatus()) {
            if (this.getSaldo() > v) {
                this.setSaldo(this.getSaldo() - v);
            } else {
                System.out.println("Saldo insuficiente!");
            }
        } else {
            System.out.println("Impossível sacar!");
        }
    }

    public void estadoAtual() {
        System.out.println("--------------------------------");
        System.out.println("Conta: " + this.getNumConta());
        System.out.println("Tipo: " + this.getTipo());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.isStatus());
    }
}
