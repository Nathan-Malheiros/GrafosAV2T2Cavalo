# Resolução de Problemas com Grafos - O Grafo do Cavalo 3x3

Link do Video Explicativo : https://youtu.be/6nm7wjk1XKQ

Trabalho prático 2 desenvolvido para a disciplina de Teoria dos Grafos, orientado pelo **Prof. Me. Ricardo Carubbi**. O projeto consiste na modelagem dos movimentos de um cavalo em um tabuleiro de xadrez 3x3 utilizando grafos e a biblioteca `algs4`.

## 👥 Equipe
* Nathan
* Marcos
* Julia

*(Obs: Edite os nomes caso a equipe tenha mudado neste trabalho)*

## 📋 Sobre o Projeto
O programa utiliza as classes padrão da biblioteca `algs4` para representar cada casa de um tabuleiro 3x3 como um vértice. Duas casas são ligadas por uma aresta sempre que um cavalo de xadrez puder sair de uma delas e chegar à outra em um único movimento válido em "L".

### Mapeamento dos Vértices (Ordem de Leitura)
A numeração segue a ordem da esquerda para a direita e de cima para baixo:
* **Linha 0:** (0,0) -> **0** | (0,1) -> **1** | (0,2) -> **2**
* **Linha 1:** (1,0) -> **3** | (1,1) -> **4** | (1,2) -> **5**
* **Linha 2:** (2,0) -> **6** | (2,1) -> **7** | (2,2) -> **8**

*Nota: O vértice 4 (centro do tabuleiro) é isolado, pois não há movimentos válidos para o cavalo a partir ou em direção a ele em um grid 3x3.*

## 🛠️ Funcionalidades
O programa processa o grafo e responde a cinco perguntas estruturais:
1. Qual é a estrutura do grafo na forma de **lista de adjacência**?
2. Quais e quantas são as **componentes conexas** do grafo?
3. Qual é a **distância mínima** (quantidade de movimentos) entre as posições (0,0) e (2,2) usando BFS?
4. O grafo possui **ciclo**? (Inclui análise de complexidade de tempo e espaço do algoritmo DFS utilizado).
5. Quais são os vértices que compõem o **ciclo encontrado**?

## 📂 Estrutura de Pastas
```text
t2-cavalo/
├── README.md
├── dados/
│   └── entrada.txt              # Definição do Grafo (V, E e pares de arestas do cavalo)
└── src/
    ├── Main.java                # Ponto de entrada que gera as respostas
    ├── Graph.java               # Estrutura base do Grafo
    ├── CC.java                  # Algoritmo de Componentes Conexas
    ├── Cycle.java               # Algoritmo de Detecção de Ciclos (DFS)
    ├── BreadthFirstPaths.java   # Algoritmo de Distância Mínima (BFS)
    └── ... (demais classes auxiliares utilizadas da algs4)