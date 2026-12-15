\# Cantina da Escola



Sistema de pedidos de uma cantina escolar, feito em Java e executado no terminal.



\## O que o programa faz



\- Menu principal com quatro opções: fazer pedido, ver relatório, fechar pedido e sair

\- Cardápio com 3 itens (salgado, suco e bolo), com preço e quantidade

\- Validação de opção inválida e de quantidade inválida

\- Fechamento de pedido com desconto de 10% para aluno com carteirinha em pedidos a partir de R$ 50

\- Relatório com o total recebido no dia, a quantidade vendida de cada item e o item mais vendido



\## Como rodar



1\. Abrir o projeto no IntelliJ IDEA

2\. Executar a classe `CantinaDaEscola`

3\. Usar o menu digitando o número da opção



\## O que eu pratiquei



\- Laço `while` para repetir o menu até o usuário sair

\- `switch` para escolher o item do cardápio

\- `if`, `else if` e `else`, inclusive com condições aninhadas

\- Comparação de textos com `equals` e condições com `\&\&`

\- Acumuladores (total do dia, quantidade por item)

\- Métodos para organizar os menus

\- Separar dado do pedido (que reinicia) de dado acumulado (que não reinicia)



\## Próximos passos



\- Organizar o cálculo do desconto em métodos

\- Guardar vários itens com `ArrayList` e criar classes para `Item` e `Pedido`

