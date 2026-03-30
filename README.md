# Algoritmo de Lotação Máxima — Sala de Espera

## 📋 Visão Geral

Este projeto implementa um algoritmo eficiente para calcular a ocupação máxima simultânea de uma sala de espera. Dado um conjunto de registros de entrada e saída de passageiros, o sistema determina qual foi o pico de ocupação durante o período analisado.

---

## 1. Contexto e Objetivo

O problema consiste em determinar, dado um conjunto de registros de entrada e saída de passageiros em uma sala de espera, qual foi o pico de ocupação simultânea ao longo do período analisado.

**Formalmente:**

- Recebemos um número **N** de passageiros
- Um vetor **E** com os instantes de entrada de cada passageiro
- Um vetor **S** com os instantes de saída

**Objetivo:** Retornar o maior número de passageiros presentes ao mesmo tempo na sala.

---

## 2. Estratégia Adotada — Sweep Line

A solução utiliza uma técnica conhecida como **linha de varredura** (sweep line), também chamada de abordagem baseada em eventos.

### Princípio Fundamental

Em vez de simular cada instante de tempo, consideramos apenas os momentos em que ocorrem mudanças no estado da sala: entradas e saídas.

- Cada **entrada** é representada por `+1`
- Cada **saída** é representada por `-1`
- Para **N** passageiros, geramos **2N eventos**

Essa abordagem evita verificações desnecessárias de tempo contínuo e reduz o problema a um processamento de eventos relevantes.

---

## 3. Ordenação e a Regra do Empate

Após a criação dos eventos, eles são ordenados por instante de ocorrência.

### Regra do Desempate

Em caso de dois eventos no mesmo instante, **saídas devem ser processadas antes de entradas**.

Isso garante que, quando um passageiro sai e outro entra no mesmo instante, a contagem não seja inflada incorretamente.

**Implementação:** Ordenar primeiro pelo tempo e, em caso de empate, pelo valor do evento (saída antes da entrada, pois `-1 < +1`).

---

## 4. Varredura e Registro do Pico

Após a ordenação, percorremos a lista de eventos uma única vez.

### Algoritmo

Mantemos um **contador atual** que representa o número de passageiros na sala:

1. Para cada evento:
   - Adicionar `+1` para entrada
   - Subtrair `-1` para saída
   - Atualizar a variável **pico** com o máximo valor atingido

2. Ao final da varredura, **pico** representa a lotação máxima da sala.

---

## 5. Exemplos de Verificação

### Exemplo 1

**Entrada:**

```
N = 3
Entradas: [1, 5, 7]
Saídas:   [13, 12, 9]
```

**Eventos Ordenados:**

| Tempo | Delta | Atual | Máximo | Observação           |
| ----- | ----- | ----- | ------ | -------------------- |
| 1     | +1    | 1     | 1      |                      |
| 5     | +1    | 2     | 2      |                      |
| 7     | +1    | 3     | 3      | **Pico de ocupação** |
| 9     | -1    | 2     | 3      |                      |
| 12    | -1    | 1     | 3      |                      |
| 13    | -1    | 0     | 3      |                      |

**Resultado:** `3` passageiros simultâneos

---

### Exemplo 2

**Entrada:**

```
N = 2
Entradas: [8, 10]
Saídas:   [8, 10]
```

**Análise:**
A regra do desempate entra em ação nos instantes 8 e 10: em ambos, a saída do passageiro anterior é processada antes da entrada do seguinte, de modo que a contagem nunca ultrapassa 1.

**Resultado:** `1` passageiro

---

## 💡 Para a Equipe Não Técnica

### Entendendo o Problema

Imagine que estamos acompanhando o movimento de uma sala de espera ao longo do dia. Pessoas chegam em horários diferentes e vão embora em horários diferentes.

**Nosso trabalho:** Descobrir em algum momento, qual foi o maior número de pessoas que estiveram sentadas ali ao mesmo tempo?

### Analogia da Balança Mágica

Pense na solução como se fosse o controle de acesso de um prédio comercial:

- **Quando alguém entra:** A balança sobe um pouquinho (+1)
- **Quando alguém sai:** A balança desce um pouquinho (-1)

Nosso sistema basicamente faz isso: pega todos os horários de entrada e saída e organiza como se fosse uma linha do tempo. Depois, vai "caminhando" por essa linha do tempo, anotando o peso da balança em cada momento.

### A Regra da Cadeira

Imagine duas pessoas: João sai da sala às **14h00** e Maria entra às **14h00**.

Tecnicamente, num mesmo minuto, acontecem duas coisas: uma saída e uma entrada.

Se contarmos errado, poderíamos pensar que, às 14h00, tínhamos João mais Maria, sendo que na verdade João já liberou a cadeira para ela.

**Por isso, nossa solução sempre considera:** Quando alguém sai exatamente no mesmo minuto que outro entra, a cadeira fica vazia por um instant antes de ser ocupada novamente.

Isso garante que nunca dizemos ao cliente que precisa de mais cadeiras do que realmente precisa.

### Como Garantimos que Não Erramos

Em vez de verificar minuto a minuto do relógio, nosso método olha apenas para os momentos que realmente importam: os horários em que alguém chega ou vai embora.

É como se, em vez de filmar a sala 24 horas por dia para depois assistir tudo, a gente tirasse fotos apenas nos instantes exatos de movimentação de portas.

Durante essa "varredura" nos pontos importantes, mantemos um contador (aquele da balança). Sempre que ele marca um número alto, a gente anota. No final, o maior número anotado é exatamente a resposta que o cliente precisa.

### Exemplo Prático

```
Ana:    10h00 → 11h00
Bruno:  10h30 → 11h30
Carlos: 10h45 → 12h00
```

**Ocupação ao longo do tempo:**

```
10h00:  1 pessoa (Ana entra)
10h30:  2 pessoas (Bruno entra)
10h45:  3 pessoas ← PICO (Carlos entra)
11h00:  2 pessoas (Ana sai)
11h30:  1 pessoa (Bruno sai)
12h00:  0 pessoas (Carlos sai)
```

**Resultado esperado:** `3` pessoas no pico 🎯

---

## 🚀 Implementação

### Classe Principal: `SalaDeEspera.java`

A solução está implementada na classe `SalaDeEspera` com os seguintes componentes:

#### Classe Interna: `Evento`

```java
private static class Evento {
    int instante;  // Momento do evento
    int delta;     // +1 para entrada, -1 para saída
}
```

#### Método Principal: `calcularPico()`

- Cria eventos para todas as entradas e saídas
- Ordena eventos por instante (e aplicando regra do desempate)
- Varre os eventos acumulando o contador
- Retorna o pico máximo encontrado

#### Complexidade

- **Tempo:** O(N log N) — dominado pela ordenação
- **Espaço:** O(N) — para armazenar os 2N eventos

---

## 📝 Como Usar

### Entrada

```
N (número de passageiros)
Entradas: E₁ E₂ E₃ ... Eₙ
Saídas:   S₁ S₂ S₃ ... Sₙ
```

### Execução

```bash
javac SalaDeEspera.java
java SalaDeEspera
```

### Saída

Um número inteiro representando a lotação máxima.

---

## ✅ Conclusão

A solução proposta é:

- **Eficiente:** O(N log N) em tempo
- **Simples:** Código limpo e direto
- **Escalável:** Funciona bem mesmo para volumes maiores de dados
- **Precisa:** Garante conformidade com as regras do problema

Ao transformar o problema em eventos e ordenar as mudanças de estado, é possível calcular com precisão o pico de ocupação da sala de espera.

---
