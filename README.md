# Sistema Financeiro em Java — Programação Orientada a Objetos

## Sobre o projeto

Este projeto consiste no desenvolvimento de um sistema financeiro simples utilizando a linguagem Java, como atividade acadêmica para praticar os conceitos de **Programação Orientada a Objetos (POO)**.

A aplicação permite trabalhar com diferentes formas de pagamento, como faturas, boletos e pagamentos de funcionários, diferenciando funcionários assalariados e horistas.

O principal objetivo do projeto foi aplicar conceitos de orientação a objetos na estruturação das classes e na reutilização de código.

## Funcionalidades

O sistema permite:

- Calcular o pagamento de uma fatura com base na quantidade e no preço dos itens.
- Calcular o salário de funcionários assalariados.
- Calcular o pagamento de funcionários horistas com base nas horas trabalhadas e no valor por hora.
- Registrar informações de boletos e consultar seus valores.
- Identificar diferentes modalidades de pagamento por meio de entradas do usuário.
- Exibir informações e valores calculados.

## Conceitos de Programação Orientada a Objetos aplicados

### 1. Encapsulamento

Utilização de atributos privados e métodos de acesso (*getters* e *setters*) para controlar o acesso e a alteração de informações dos objetos.

Exemplo: classes `Fatura`, `FuncionarioHorista` e `Boleto`.

### 2. Herança

Utilização da herança para permitir que diferentes tipos de funcionários compartilhem características e comportamentos de uma classe principal.

A classe abstrata `Funcionario` serve como base para:

- `FuncionarioAssalariado`
- `FuncionarioHorista`

As classes especializadas reutilizam o construtor da classe principal por meio de `super()`.

### 3. Abstração

Utilização da classe abstrata `Funcionario`, que representa uma estrutura geral de funcionário e define o método abstrato `getPagamento()`.

Cada classe derivada implementa sua própria forma de calcular o pagamento.

### 4. Polimorfismo

Utilização do método `getPagamento()` em diferentes classes, permitindo que cada tipo de pagamento apresente sua própria implementação.

A interface `Pagavel` estabelece um contrato para as classes que precisam fornecer o cálculo do pagamento.

As classes que implementam essa interface são:

- `Fatura`
- `Funcionario`
- `Boleto`

Dessa forma, diferentes objetos podem ser tratados por meio de uma referência do tipo `Pagavel`.

### 5. Interfaces

A interface `Pagavel` define o método `getPagamento()`, que deve ser implementado pelas classes responsáveis por representar diferentes modalidades de pagamento.

## Estrutura do projeto

| Arquivo | Responsabilidade |
|---|---|
| `SistemaFinanceiro.java` | Classe principal responsável pela interação com o usuário e execução do sistema. |
| `Pagavel.java` | Interface que define o método de cálculo do pagamento. |
| `Funcionario.java` | Classe abstrata que representa a estrutura geral de um funcionário. |
| `FuncionarioAssalariado.java` | Representa funcionários com salário mensal. |
| `FuncionarioHorista.java` | Representa funcionários remunerados por hora trabalhada. |
| `Fatura.java` | Representa uma fatura calculada pela quantidade e preço dos itens. |
| `Boleto.java` | Representa um boleto e suas informações de pagamento. |

## Tecnologias utilizadas

- Java
- Programação Orientada a Objetos
- Biblioteca `java.util.Scanner` para entrada de dados pelo terminal.

## Como executar

1. Certifique-se de ter o JDK instalado.
2. Baixe ou clone este repositório.
3. Abra o terminal na pasta onde estão os arquivos Java.
4. Compile os arquivos:

```bash
javac *.java
```

5. Execute a classe principal:

```bash
java SistemaFinanceiro
```

## Contexto acadêmico

Projeto desenvolvido durante a graduação em Análise e Desenvolvimento de Sistemas, como atividade prática de Programação Orientada a Objetos.

O desenvolvimento teve como objetivo exercitar a criação e organização de classes, a reutilização de código e a aplicação dos principais pilares da orientação a objetos em Java.
