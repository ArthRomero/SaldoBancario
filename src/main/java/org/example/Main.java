package org.example;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        System.out.println("--- INÍCIO DA OPERAÇÃO ---");

        try {
            // MUDANÇA DE PARÂMETROS PARA OS CENÁRIOS:
            // Cenário A: conta.sacar(200.0);  -> Roda com sucesso
            // Cenário B: conta.sacar(600.0);  -> Cai no catch específico
            // Cenário C: conta.sacar(null);   -> Cai no catch genérico (NullPointerException)

            conta.sacar(200.0);

        } catch (SaldoInsuficiente e) {
            // Catch Específico
            System.err.println("Capturado no Catch Específico: " + e.getMessage());

        } catch (Exception e) {
            // Catch Genérico
            System.err.println("Capturado no Catch Genérico: Ocorreu uma falha inesperada no sistema.");
            System.err.println("Tipo do erro: " + e.getClass().getSimpleName());

        } finally {
            // Bloco Obrigatório de Limpeza/Log
            System.out.println("Conexões e recursos foram devidamente encerrados.");
        }

        System.out.println("--- FIM DA OPERAÇÃO ---");
    }
}
