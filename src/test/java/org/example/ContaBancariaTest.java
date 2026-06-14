package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContaBancariaTest {

    @Test
    @DisplayName("Cenário B: Deve lançar SaldoInsuficiente quando o saque for maior que o saldo")
    void deveLancarSaldoInsuficiente() throws Exception {
        ContaBancaria conta = new ContaBancaria();

        assertThrows(SaldoInsuficiente.class, () -> {
            conta.sacar(600.0);
        });
    }

    @Test
    @DisplayName("Cenário C.1: Deve lançar NullPointerException quando o valor for nulo")
    void deveLancarErroParaValorNulo() {
        ContaBancaria conta = new ContaBancaria();

        assertThrows(NullPointerException.class, () -> {
            conta.sacar(null);
        });
    }

    @Test
    @DisplayName("Cenário C.2: Deve lançar ArithmeticException quando o valor for zero")
    void deveLancarErroParaValorZero() {
        ContaBancaria conta = new ContaBancaria();

        assertThrows(ArithmeticException.class, () -> {
            conta.sacar(0.0);
        });
    }
}