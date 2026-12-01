# Mini Mercado - Projeto A3

Sistema de mini mercado em Java pra rodar no terminal. Tem cadastro de produto e cliente, compra e controle de estoque. Os dados ficam salvos em CSV.

## Como rodar

Precisa do Java instalado (11 ou mais novo).

No IntelliJ: abre a pasta do projeto, vai em src/superMarket/SuperMarket.java e roda o main.

Pelo terminal, na pasta do projeto:

```
javac -encoding UTF-8 -d out src/superMarket/*.java
java -cp out superMarket.SuperMarket
```

Tem que rodar da pasta do projeto porque o produtos.csv e o clientes.csv ficam lá.

## O que faz

Menu principal:

```
1. Produtos
2. Clientes
3. Realizar Compra
4. Controle de Estoque
0. Sair
```

- Produtos e Clientes: cadastrar, listar, buscar, alterar e remover
- Compra: pergunta se é cadastrado, pede o CPF, vai adicionando produto e quantidade e no final mostra os itens, subtotal e total
- Estoque: a compra já tira do estoque e salva no CSV. Se pedir mais do que tem, dá erro e não vende o item. No menu 4 dá pra ver o estoque, repor e ver o que tá acabando

Se digitar coisa errada (letra no lugar de número, campo vazio, CPF repetido etc.) o programa avisa e pergunta de novo.

## Arquivos

produtos.csv
```
codigo;nome;preco;estoque
1;Coca-Cola;5.5;10
```

clientes.csv
```
cpf;nome;telefone;email
12345678900;João Silva;(11)99999-9999;joao@email.com
```

O código fica todo em src/superMarket.

## Integrante:

Guilherme Nunes Almeida