# Trixit

O Trixit é um jogo de labirinto desenvolvido em Java com JavaFX, no âmbito da unidade curricular de Programação Orientada a Objetos. O objetivo é ser o primeiro a chegar à saída. É possível jogar contra o computador ou com dois jogadores no mesmo computador.

## Requisitos

- JDK 21 ou superior.
- IntelliJ IDEA com suporte para Maven, ou Maven instalado para executar pelo terminal.

## Como executar no IntelliJ IDEA

1. Clonar ou descarregar o repositório.
2. Abrir a pasta do projeto que contém o ficheiro `pom.xml`.
3. Importar o projeto como Maven e selecionar um JDK 21 ou superior.
4. Abrir o painel **Maven** e executar o objetivo `javafx:run`.
5. No menu do jogo, escolher **Contra o computador** ou **Dois jogadores**.

## Como executar pelo terminal

Na pasta que contém o `pom.xml`, executar:

```bash
mvn javafx:run
```

## Como jogar

Em cada turno, o jogador lança o dado e escolhe uma das casas assinaladas no tabuleiro. Para entrar na saída, tem de obter o número exato de passos que faltam.

- **Estrela:** acrescenta 10 pontos.
- **Armadilha:** retira 5 pontos.
- **Casa de Ajuda (`*`) ou de Ataque (`?`):** revela uma carta que pode ser jogada de imediato ou guardada. Cada jogador pode guardar até três cartas.
- **Saída:** acrescenta 50 pontos e termina a partida.

O nível Fácil está disponível desde o início. O Médio desbloqueia com **110 pontos acumulados** e o Difícil com **260 pontos acumulados**. No ecrã final, a opção **Repetir nível** permite continuar a acumular pontos na mesma sessão.

## Organização do código

- `Game` gere as regras, os turnos e o fim da partida.
- `Board` define os labirintos e as passagens entre as casas.
- `TrixitApp` apresenta o menu, as instruções, a partida e os resultados.
- `MazeView` desenha o tabuleiro, as casas e os peões.