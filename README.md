# Labirinto — Estrutura de Dados (2.º ano)

Jogo de labirinto por turnos em **Java**, em que o mapa é um **grafo**: as salas são vértices e os corredores são arestas. Vários jogadores, humanos ou bots, competem para chegar primeiro à sala do tesouro. Projeto de grupo da unidade curricular de **Estruturas de Dados** (2.º ano).

A particularidade do projeto é que **todas as estruturas de dados foram implementadas de raiz** (listas, pilhas, filas, árvores, heaps e grafos), sem usar as coleções do Java.

## Funcionalidades

- **Mapas em JSON:** os labirintos são carregados de ficheiros JSON (`app/jsonFiles/maps`) com salas, corredores e eventos.
- **Tipos de sala:** entrada, normal, enigma (é preciso responder a uma pergunta para avançar), alavanca e tesouro.
- **Eventos nos corredores:** turno extra, perder a vez, bloquear um adversário, recuar, trocar de posição com outro jogador, baralhar todos os jogadores, batalha entre jogadores e encontro com criaturas.
- **Enigmas:** perguntas de escolha múltipla carregadas de `app/jsonFiles/enigmas.json`.
- **Jogadores humanos e bots:** os bots escolhem o caminho com um sistema de prioridades, memória das salas por onde passaram e capacidade de recuar.
- **Caminho mais curto:** cálculo do caminho mínimo entre a entrada e o tesouro sobre o grafo (disponível como "cheat code").
- **Editor de mapas (Workshop):** criar e editar labirintos, incluindo um editor visual.
- **Interface gráfica em Swing:** visualização do grafo do labirinto e do jogo em curso.
- **Relatórios:** no fim de cada jogo é exportado um relatório em JSON com o percurso de cada jogador (`app/reports`).

## Estruturas de dados implementadas (`livrarias/`)

| Tipo | Implementações |
|---|---|
| Listas | `ArrayList`, `ArrayOrderedList`, `ArrayUnorderedList`, `LinkedList`, `UnorderedLinkedList` |
| Pilhas | `ArrayStack`, `LinkedStack` |
| Filas | `CircularArrayQueue`, `LinkedQueue`, `StackQueue` |
| Árvores | `LinkedBinaryTree`, `ArrayBinaryTree`, `LinkedBinarySearchTree`, `AVLTree` |
| Heaps | `MinHeap`, `ArrayPriorityQueue` |
| Grafos | `NetworkImpl` (grafo pesado, com caminho mais curto) |

Cada estrutura tem a sua interface ADT (`ListADT`, `StackADT`, `QueueADT`, `GraphADT`, …) e exceções próprias. O grafo e a lista ligada têm testes unitários em JUnit 5 (14 testes, em `livrarias/src/test`).

## Arquitetura (`app/`)

| Pacote | Responsabilidade |
|---|---|
| `domain` | Modelo do jogo: labirinto (grafo), salas, corredores, jogadores, enigmas e eventos |
| `engine` | Motor do jogo: turnos, fila de jogadores, navegação de humanos e bots, despacho de eventos |
| `dataio` | Leitura e escrita de JSON (mapas, enigmas e relatórios) |
| `launcher` | Arranque, menu principal, configuração de jogadores e editor de mapas |
| `ui` | Interface gráfica (Swing) e as interfaces que separam o motor do jogo da apresentação |
| `reports` | Geração dos relatórios de jogo |

O código usa vários padrões de desenho: **Strategy** (navegação, resolução de salas, eventos e parsing), **Factory** (salas, eventos e jogadores) e interfaces para separar o motor do jogo da interface.

## Tecnologias

- Java 21
- Gradle (projeto com dois módulos: `app` e `livrarias`)
- JSON Simple, para ler e escrever JSON
- JUnit 5, PMD e JaCoCo

## Como executar

Na raiz do repositório:

```bash
# Windows
gradlew.bat run

# Linux / macOS
./gradlew run
```

Para correr os testes:

```bash
gradlew.bat test
```
