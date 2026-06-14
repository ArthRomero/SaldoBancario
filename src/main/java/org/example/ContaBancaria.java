package org.example;

public class ContaBancaria {
    private double saldo = 500.0;


    public void sacar(Double valor) throws SaldoInsuficiente {
        // Provoca o Cenário C se o objeto 'valor' vier nulo (NullPointerException)
        if (valor == null) {
            System.out.println("[Sistema] Processando valor nulo...");
        }

        if (valor == 0) {
            System.out.println("[Sistema] Processando valor nulo...");
            int erroProposital = 10 / 0;
        }

        // Provoca o Cenário B (Regra de negócio violada)
        if (valor > this.saldo) {
            throw new SaldoInsuficiente("Erro: Saldo insuficiente para realizar o saque de R$ " + valor);
        }

        // Cenário A (Sucesso)
        this.saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado com sucesso! Saldo atual: R$ " + this.saldo);
    }
}
