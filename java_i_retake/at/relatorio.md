---
title: "Assessment: Fundamentos de Desenvolvimento com Java"
author: "Paulo Queiroz"
lang: pt-BR
---

# Sobre o sistema

O sistema controla uma locadora de jogos. A entidade central é `Game`, com os subtipos `ConsoleGame` (jogos de console) e `BoardGame` (jogos de tabuleiro). Cada jogo tem um histórico de aluguéis, um gênero, uma diária e um código no formato `ABC1234`.

|                     | Jogo de console                               | Jogo de tabuleiro                    |
| ------------------- | --------------------------------------------- | ------------------------------------ |
| Atributos próprios  | plataforma e estado do disco                  | máximo de jogadores e peças faltando |
| Prazo               | 7 dias                                        | 14 dias                              |
| Pode ser alugado se | não está alugado e o disco está em bom estado | não está alugado e não faltam peças  |

O atraso gera multa de 1,5 diária por dia. Acima de 7 dias de atraso ou de R$ 100,00 de multa, a situação passa a ser "Atraso grave".

A classe principal é `GameRentalApp`. A opção 10 do menu abre as demonstrações dos exercícios 3 a 12.

**Vídeo:** <https://youtu.be/frBfJF8xIwg>

Professor, perdão pelo tamanho do vídeo. Foi minha terceira gravação, já estava rouco e não consegui regravar.

# Exercício 1

Compilar, dentro da pasta do projeto:

```
javac --release 21 -encoding UTF-8 -d out src/*.java
```

Executar:

```
java -cp out GameRentalApp
```

O `javac` não gera instruções para um processador específico. Ele gera bytecode, um formato intermediário gravado nos arquivos `.class`. Quem executa o bytecode é a JVM, que o traduz para as instruções da máquina em que está rodando. Existe uma JVM para cada sistema operacional, mas todas entendem o mesmo bytecode. Por isso os mesmos arquivos `.class` rodam no Windows, no Linux ou no macOS, desde que a JVM seja de versão igual ou superior à usada como alvo na compilação.

# Exercício 2

## JShell

| Expressão                       | Tipo      | Resultado |
| ------------------------------- | --------- | --------- |
| `int daysLate = 17 - 7`         | `int`     | `10`      |
| `double dailyRate = 8.5`        | `double`  | `8.5`     |
| `daysLate * dailyRate * 1.5`    | `double`  | `127.5`   |
| `daysLate > 7 && dailyRate > 5` | `boolean` | `true`    |

As expressões simulam a multa de um jogo de console devolvido após 17 dias, com prazo de 7.

## Código escrito sem IA

O método calcula o valor total de um aluguel, com desconto sobre os dias que passam de um limite.

```java
public static double calculateTotalWithDiscount(int days, double dailyRate, int discountAfterDays, double discountRate) {
    if (!(discountRate >= 0 && discountRate <= 1)) {
        throw new IllegalArgumentException("Discount rate must be between 0 and 1");
    }

    double total = days * dailyRate;

    if (discountAfterDays > 0 && discountRate > 0 && days > discountAfterDays) {
        total -= (days - discountAfterDays) * discountRate * dailyRate;
    }

    return total;
}
```

Teste: 10 dias a R$ 12,00, com 20% de desconto após 7 dias, resulta em R$ 112,80.

## Explicação da IA

**Ferramenta utilizada:** Claude Code.

**Resumo da explicação:** A explicação foi pedida sobre a primeira versão do código, que declarava os parâmetros do desconto como `int?` e `double?` e não validava a taxa. A IA apontou que essa sintaxe é de C# e não compila em Java, em que tipos primitivos não aceitam `null`. Explicou que `days * dailyRate` converte o `int` para `double` automaticamente, que o `&&` para no primeiro valor falso e que o desconto vale só para os dias excedentes, não para o aluguel inteiro. Também apontou que uma taxa de `20` em vez de `0.2` geraria um total negativo. O código acima é a versão corrigida depois da explicação.

**Avaliação crítica:** Estava correta e fácil de entender. Acabei confundindo as sintaxes entre Java e C# e não me toquei que havia esquecido de adicionar qualquer tipo de validação para os valores de `discountRate`.

## Tutor socrático: JDK e JVM

Ferramenta utilizada: Claude Code.

**Pergunta 1 da IA:** Imagine que você vai mandar a locadora para um amigo que só quer usar o programa, sem mexer no código, e envia apenas a pasta `out/` com os arquivos `.class`. Qual dos dois comandos (`javac` e `java`) ele precisa ter na máquina, qual ele não precisa, e por quê?

**Resposta:** Ele só precisa do java. O javac é utilizado para compilar o código. Já o java executa os arquivos compilados na JVM.

**Pergunta 2 da IA:** Você instalou só o JDK, nunca instalou uma JVM separadamente, e mesmo assim a locadora roda. O que isso indica sobre a relação entre o JDK e a JVM? E, além do `javac`, que outra ferramenta usada neste trabalho veio junto com o JDK e não faria falta para o seu amigo?

**Resposta:** O JDK provavelmente inclui a própria JVM, sem precisar que eu a instale separadamente. Não sei o que mais veio com o JDK...

**Pergunta 3 da IA:** (após a pista de que, no Exercício 2, há uma ferramenta em que se digita uma expressão Java e o resultado aparece na hora) Que ferramenta é essa? Para quem esse tipo de ferramenta existe, para quem desenvolve ou para quem só usa o programa? A partir disso, o que o JDK tem que a JVM sozinha não tem?

**Resposta:** O JDK provavelmente inclui a própria JVM, sem precisar que eu a instale separadamente. O JDK também inclui outras ferramentas úteis para desenvolvimento, como o JShell, que não fariam falta para alguém que só vai executar o programa.

**Conclusão:** O JDK é uma coleção de ferramentas para desenvolvimento de programas em Java que inclui o javac (programa que compila código Java para bytecode) e a JVM (ferramenta capaz de executar programas já compilados). Alguém que só vai executar um programa não precisa do JDK completo, apenas da JVM, que pode ser distribuída de outras maneiras, como o JRE, por exemplo.

# Exercício 5

Em `GameRecordParser`, separar os campos, normalizar o código e validar o código são métodos independentes. Cada um pode ser entendido e testado sozinho, e uma mudança no formato do código fica em um só lugar. A divisão também permite reaproveitamento: o cadastro pelo menu usa a mesma normalização e a mesma validação do lote de registros.

A sobrecarga está nos dois métodos `isValidCode`, que têm o mesmo nome e parâmetros diferentes. Um recebe uma `String` e retorna `boolean`; o outro recebe `String[]` e retorna `boolean[]`. O compilador escolhe a versão pelo tipo do argumento. A versão do array chama a versão individual, então a regra não se repete.

# Exercício 8

Sem a interface, cada ponto que precisa saber se um jogo pode ser alugado teria que descobrir o subtipo e aplicar a regra correspondente. Um novo subtipo obrigaria a revisar todos esses pontos. Com `Rentable`, cada subtipo implementa `canBeRented()` com sua própria regra e o restante do sistema apenas chama o método. O polimorfismo escolhe a implementação correta em tempo de execução.

# Exercício 12

Um critério de filtro é só uma condição que recebe um jogo e responde sim ou não. A lambda escreve essa condição diretamente, sem criar uma classe para cada critério. Como `RentalStore.filter` recebe um `GameFilter`, novos filtros não exigem mudança na loja.

O pattern matching em `StoreReports.printHighlight` verifica o subtipo e já entrega a variável convertida. Assim a mensagem usa `getPlatform()` ou `getMaxPlayers()`, que só existem em cada subtipo, sem um cast manual.

# Evidências dos testes

Resultados obtidos ao executar o programa:

| Teste                                               | Resultado                                                               |
| --------------------------------------------------- | ----------------------------------------------------------------------- |
| Cadastrar Halo com o código `hal-2001`              | normalizado para `HAL2001` e cadastrado                                 |
| Alugar `HAL2001`                                    | aluguel concluído, prazo de 7 dias                                      |
| Alugar `HAL2001` de novo                            | `Aluguel recusado: Halo já está alugado.`                               |
| Devolver `HAL2001` após 7 dias                      | No prazo, multa de R$ 0,00                                              |
| Devolver `HAL2001` após 17 dias (diária de R$ 8,50) | Atraso grave, multa de R$ 127,50                                        |
| Devolver `UNO1971` após 16 dias (diária de R$ 5,00) | Atrasado, multa de R$ 15,00                                             |
| Alugar jogo com disco danificado                    | `Aluguel recusado: The Witcher 3 não está em condições de ser alugado.` |
| Alugar código inexistente                           | `Aluguel recusado: Não existe jogo com o código XXX0000.`               |
| Buscar `UNO1971` após o cadastro                    | estante 3, posição 3                                                    |
| Buscar `ZZZ0000`                                    | código não existe nas estantes                                          |
| Alterar a diária de Catan para -5                   | recusada, valor anterior de R$ 8,00 mantido                             |

Trecho de `historico_operacoes.txt`:

```
19/12/2026 22:05:03 - Aluguel de HAL2001 concluído para Ana
19/12/2026 22:05:03 - Aluguel de HAL2001 recusado: Halo já está alugado.
19/12/2026 22:05:03 - Devolução de HAL2001 concluída: No prazo, multa de R$ 0,00
```

# Exercício 13

## Apoio de IA em uma decisão de design

**Ferramenta utilizada:** Claude Code.

**Dúvida:** no planejamento do trabalho com a IA, surgiu a questão de organizar o AT em um projeto único ou em uma pasta por exercício, como nos TPs.

**Sugestão recebida:** usar um projeto único, com o sistema integrado no menu principal e um submenu para demonstrar os exercícios anteriores, porque o enunciado pede para não tratar cada exercício como um programa isolado.

**Decisão:** sugestão aceita.

**Justificativa:** É muito mais fácil trabalhar em um projeto longo em um único diretório do que separar as etapas por exercício. Fazer um projeto só que cresce à medida que novos requisitos são implementados foi exatamente a pedida do AT.

## Itens facultativos

A persistência em JSON e o `record` de resumo não foram implementados. A opção "Resumo do sistema" do menu mostra o total de jogos, os disponíveis e a quantidade por gênero.

## Conclusão técnica

**Regras na loja, mensagens no atendimento.** `RentalStore` decide se uma operação é permitida e lança `RentalException` quando não é. `RentalDesk` trata a exceção, mostra a mensagem, conta a tentativa e grava o histórico. Com isso, a regra não depende do console, e o menu e as demonstrações usam o mesmo fluxo.

**Estantes montadas a partir do catálogo.** `GameShelves` recebe os códigos dos jogos cadastrados, ordena com `Arrays.sort` e os distribui no array bidimensional. A ordenação é o que permite a busca binária. Manter um único catálogo evita que a estante e a loja fiquem diferentes: um jogo recém-cadastrado já aparece na busca. O custo é remontar as estantes a cada consulta, o que é irrelevante para o tamanho deste sistema.

# Uso geral de IA no projeto

Fiz uso de IA para agilizar o processo de desenvolvimento do AT, como a inicialização do projeto (scaffolding), auxílio para testar o código, conversas que levaram a decisões sobre estrutura do código e arquivos, e a organização dos relatórios. Como de costume, sempre peço para que um agente de IA revise o código antes de enviá-lo para o GitHub.
