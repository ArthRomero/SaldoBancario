# Sistema de Conta Bancária - Tratamento de Exceções & Testes Unitários

Este projeto foi desenvolvido como um trabalho acadêmico focado na aplicação prática de estruturas de controle de erros (`try-catch-finally`), criação de exceções personalizadas e automação de testes utilizando o framework **JUnit 5** em ambiente Java gerenciado pelo Maven.

## 🚀 Funcionalidades e Cenários Testados

O sistema simula operações de saque em uma conta bancária e é blindado contra falhas através de uma arquitetura resiliente que cobre os seguintes cenários:

* **Cenário A (Sucesso):** Realização de saque com valor válido e saldo disponível.
* **Cenário B (Exceção Personalizada):** Disparo da exceção customizada `SaldoInsuficiente` ao tentar sacar um valor maior que o saldo em conta.
* **Cenário C.1 (Erro de Ponteiro Nulo):** Intercepção nativa de `NullPointerException` caso o valor enviado para o método seja nulo.
* **Cenário C.2 (Erro Aritmético):** Intercepção de `ArithmeticException` induzida através de uma função auxiliar caso o valor do saque informado seja igual a zero.

## 📦 Estrutura do Projeto

O código foi modularizado seguindo os princípios de responsabilidade única e Clean Code, dividindo-se em arquivos específicos dentro do pacote `org.example`:

```text
├── src
│   ├── main
│   │   └── java
│   │       └── org
│   │           └── example
│   │               ├── ContaBancaria.java       # Classe de negócio e validações
│   │               ├── Main.java                # Classe de controle com bloco try-catch-finally
│   │               └── SaldoInsuficiente.java   # Exceção personalizada (Checked Exception)
│   └── test
│       └── java
│           └── org
│               └── example
│                   └── ContaBancariaTest.java   # Suite de Testes Unitários (JUnit 5)
├── pom.xml                                      # Gerenciador de dependências Maven
└── README.md
