# Projeto AS - Algoritmos e Estruturas de Dados

**Lucas Leonardo Toterol**

## 1. Resumo e regras

Cada Jogador deve administrar seu saldo e clubes, buscando finalizar a partida com o maior patrimônio(saldo + valor originais dos clubes).

A partida termina quando todos os jogadores alcançarem o limite de rodadas ou quando restar apenas 1 jogador ativo.

Cada jogador recebe o Patrocínio ao passar pela casa de Início, retroceder não aplica esta regra, sendo controlada pelo atributo voltasPendentes na Classe Jogador.

Clubes com o Banco como proprietário podem ser comprados pelo valor de aquisição. Ao parar em um clube pertencente a outro jogador deve-se pagar a taxa de mando que é 10% do valor
de aquisição do clube(editável pelo menu dos clubes).

Folha Salarial é 1% do valor de aquisição e Premiação de Títulos é 2%.

Efeitos de cartas são aplicados imediatamente, avanços ou regressos via Sorte/revés não sorteiam uma nova carta.

Caso o jogador não consiga pagar uma cobrança, ele vende automaticamente seus clubes do menor para o maior por 50% do valor de aquisição, até pagar a cobrança ou ir a falência.
Os clubes vendidos retornam ao banco e os multiplicadores de taxa resetam para 1,0.


## 2. Jogadores e clubes

Jogadores, clubes e cartas ficam em ArrayList.

Jogadores são salvos na classe Partida, organizada pela ordem de cadastro

while (indice < clubesJogador.size()
&& clubesJogador.get(indice).getValor() <= clube.getValor()) {
indice++;
}
clubesJogador.add(indice, clube);

![Cadastro_Jogador_1.jpeg](Screenshots/Cadastro%20Jogador%201.jpeg)
*Screenshot S1a - Cadastro Jogador*
![Cadastro_Jogador_2.jpeg](Screenshots/Cadastro%20Jogador%202.jpeg)
*Screenshot S1b - Cadastro Jogador*


Clubes também são salvas na classe partida, cada jogador também mantém uma lista dos clubes que possui, organizada pelo valor original, do menor para o maior.

while (indice < clubesJogador.size()
&& clubesJogador.get(indice).getValor() <= clube.getValor()) {
indice++;
}
clubesJogador.add(indice, clube);

![Cadastro_Clube_1.jpeg](ScreenCshots/Cadastro%20Clube%201.jpeg)
*Screenshot S2a - Cadastro Clube*
![adastro_Clube_2.jpeg](Screenshots/Cadastro%20Clube%202.jpeg)
*Screenshot S2b - Cadastro Clube*


## 3. lista dupla ligada circular

Os nós do tabuleiro são as Casas, cada qual armazena a referência da anterior e a próxima, permitindo percorrer o tabuleiro em qualquer sentido.

![Classe_Tabuleiro.jpeg](Screenshots/Classe%20Tabuleiro.jpeg)
*Screenshot S3a - Classe Tabuleiro*
![Classe_Casa.jpeg](Screenshots/Classe%20Casa.jpeg)
*Screenshot S3b - Classe Casa*

Inicialmente pretendia-se usar Tabuleiro para controlar turno e posição de cada jogador, porém durante o desenvolvimento foi optado por guardar a informação diretamente
em cada Jogador. O atributo permaneceu em Tabuleiro, mas é irrelevante.

Cada Casa representa ou uma casa especial ou um Clube, identificada pelo seu atributo TipoCasa.

## 4. Pilha

Baralho e descarte são executados como pilhas, a carta sai do topo e depois de usada vai para o descarte. Se o baralho acaba, o descarte é embaralhado com o método Fisher-Yates e 
readicionado ao baralho.

![Baralho.jpeg](Screenshots/Baralho.jpeg)
*Screenshot S4a - Classe Baralho*
![NoCarta.jpeg](Screenshots/NoCarta.jpeg)
*Screenshot S4b - Classe NoCarta*

Cartas são salvas na classe Partida.

String nome = Validador.lerTexto(scanner, "Nome ou descrição da carta: ");
System.out.println("Tipos disponíveis:");
TipoCarta tipo = escolherTipo();
if (tipo == null) return;
partida.adicionarCarta(criarCarta(nome, tipo));
System.out.println("Carta cadastrada.");

![Cadastro_Carta_1.jpeg](Screenshots/Cadastro%20Carta%201.jpeg)
*Screenshot S4c - Cadastro Carta*
![Cadastro_Carta_2.jpeg](Screenshots/Cadastro%20Carta%202.jpeg)
*Screenshot S4d - Cadastro Carta*

## 5. Filas

O histórico usa uma fila própria de capacidade configurável, por padrão recebe até 10 entradas. Quando atinge o limite, remove a entrada mais antiga.
Cada registro inclui rodada, jogador, dados, destino, efeito e saldo antes e depois.

A ordem do turno dos jogadores também é uma Fila.

![Fila.jpeg](Screenshots/Fila.jpeg)
*Screenshot S?a - Histórico*

## 6. Passagem pelo Início

O movimento normal verifica cada casa percorrida. Ao chegar ao Início avançando, 
o jogador recebe o patrocínio, a não ser que precise compensar uma volta pendente. Ao retroceder, o Início não pag, registrando a pendência.

![Avancar.jpeg](Screenshots/Avancar.jpeg)
*Screenshot S8a - Patrocinio*
![Retroceder.jpeg](Screenshots/Retroceder.jpeg)
*Screenshot S9a - Patrocinio sem Receber*

## 7. Funcionamento da partida

O modo de teste permite informar os dados e escolher a carta que ficará no topo.
O modo automático toma as decisões de compra e simula a partida até o fim. 

![Compra_Clube.jpeg](Screenshots/Compra%20Clube.jpeg)
*Screenshot S10 - Compra de Clube*
![Falencia.jpeg](Screenshots/Falencia.jpeg)
*Screenshot S11,S13,S14 - Taxa de Mando, Falência, Classificação*

## 8. Estruturas e ferramentas utilizadas

- **Lista circular dupla ligada: tabuleiro e Casa**
- **Pilha: baralho e descarte.**
- **Filas: histórico e ordem de turnos.**
- **Fisher–Yates: embaralhamento do baralho.**
- **ArrayList: cadastro de jogadores, clubes e cartas**
- **Codex: suporte para revisão de lógica e typos, documentação.**
