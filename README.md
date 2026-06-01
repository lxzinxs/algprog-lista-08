# ⚡ Java Functions: Modularização e Métodos Estáticos

Este repositório contém um conjunto de exercícios práticos desenvolvidos em **Java** com foco em **modularização**, criação de métodos estáticos (funções), passagem de parâmetros por valor e manipulação de retornos de dados.

---

## 📂 Lista de Exercícios e Funcionalidades

Os programas utilizam funções para isolar as regras de negócio do fluxo principal de execução (`main`):

* **Exercício 01 (Gerador de Pirâmide Repetitiva)**: Recebe um valor inteiro `n` e aciona uma função que gera uma estrutura de pirâmide no terminal. Cada linha `i` imprime o número do próprio índice repetido `i` vezes.
* **Exercício 02 (Gerador de Sequência Crescente)**: Semelhante ao primeiro, mas a função gera uma pirâmide onde cada linha exibe uma sequência contínua e crescente de `1` até o índice atual da linha `i`.
* **Exercício 03 (Calculadora de Soma Trinomial)**: Implementa uma função matemática pura que recebe três argumentos inteiros como parâmetros de entrada e retorna o valor consolidado da soma.
* **Exercício 04 (Verificador de Sinal Numérico)**: Desenvolve uma função de análise de dados que avalia um argumento numérico e retorna o caractere `'P'` se o número for estritamente positivo, ou `'N'` se for zero ou negativo.
* **Exercício 05 (Cálculo de Tributação - `somaImposto`)**: Modela uma rotina financeira que recebe a taxa percentual de imposto e o custo base de um produto. A função calcula o imposto e retorna o valor de custo ajustado com o imposto sobre vendas embutido.
* **Exercício 06 (Conversor de Formato de Horas - 24h para 12h)**: Sistema modularizado com um loop de repetição que converte horários militares (24 horas) para o padrão convencional (12 horas A.M./P.M.). Utiliza uma função especialista para o cálculo de conversão aritmética de fusos e outra sub-rotina dedicada exclusivamente à formatação de saída dos dados no terminal.

---

## 🛠️ Conceitos Praticados

* **Assinatura de Métodos**: Definição clara de escopo, tipo de retorno (`void`, `int`, `char`, `double`) e parâmetros formais.
* **Estruturas de Repetição Aninhadas**: Loops dentro de loops (`for` aninhados) para construções geométricas de texto no console.
* **Controle de Fluxo Contínuo**: Loops de validação (`while`) com sentinelas de escolha para permitir que o utilizador repita os cálculos sem reiniciar a aplicação.
* **Princípio da Responsabilidade Única (SRP)**: Separação entre funções que realizam cálculos lógicos e funções responsáveis pela exibição de dados.

---

## 🚀 Como Executar

1. Certifique-se de que o **JDK** está instalado e configurado no seu terminal.
2. Compile o arquivo pretendido (exemplo com o Exercício 06):
   ```bash
   javac Exercicio_06.java
---
**Desenvolvido por Lucas Nery Miranda**
*Estudante de Ciência da Computação - UNA*
