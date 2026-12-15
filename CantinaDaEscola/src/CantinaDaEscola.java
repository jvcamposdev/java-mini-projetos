
import java.util.Scanner;
public class CantinaDaEscola {

    static void menuDaCantina() {
        System.out.println("====Menu da cantina====" + System.lineSeparator() +
                "1 - salgado - preco: R$ 6 " + System.lineSeparator() +
                "2 - suco - preco: R$ 4 " + System.lineSeparator() +
                "3 - bolo - preco: R$ 8 ");
    }

    static void menuDoSistema() {
        System.out.println("====menu do refeitorio da escola==== " + System.lineSeparator() +
                "1- escolha dos items da cantina " + System.lineSeparator() +
                "2- relatorio do sistema " + System.lineSeparator() +
                "3- fechamento de pedido " + System.lineSeparator() +
                "4 sair ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte opcaoDoMenu = 0;
        byte opcaoDaCantina = 0;
        String itemEscolhido = "";
        double precoDoitem = 0;
        int quantidadeDoItem = 0;
        double precoTotal = 0;
        double totalDoDia = 0;
        int numeroDePedidos = 0;
        double somaDaQuantidadeVezesPrecoDoitem = 0;
        int numeroDeVendasSalgados = 0;
        int numeroDeVendasSuco = 0;
        int numeroDeVendasBolo = 0;
        String carteirinha;
        double descontoDaOferta = 0.00;

        while (opcaoDoMenu != 4) {

            menuDoSistema();
            opcaoDoMenu = sc.nextByte();

            if (opcaoDoMenu == 1) {

                precoDoitem = 0;
                itemEscolhido = "";

                menuDaCantina();
                opcaoDaCantina = sc.nextByte();

                switch (opcaoDaCantina) {

                    case 1 -> {
                        itemEscolhido = "salgado";
                        precoDoitem = 6.0;
                    }

                    case 2 -> {
                        itemEscolhido = "suco";
                        precoDoitem = 4.0;
                    }

                    case 3 -> {
                        itemEscolhido = "bolo";
                        precoDoitem = 8.0;
                    }

                    default -> {
                        System.out.println(" opcao invalida ");
                    }
                }

                if (precoDoitem > 0) {
                    System.out.println(" quantidade: ");
                    quantidadeDoItem = sc.nextInt();

                    if (quantidadeDoItem <= 0) {
                        System.out.println(" quantidade invalida ");
                    }
                    else {
                        somaDaQuantidadeVezesPrecoDoitem = quantidadeDoItem * precoDoitem;
                        precoTotal = precoTotal + somaDaQuantidadeVezesPrecoDoitem;
                        numeroDePedidos++;

                        if (itemEscolhido.equals("salgado")) {
                            numeroDeVendasSalgados = quantidadeDoItem + numeroDeVendasSalgados;
                        }
                        else if (itemEscolhido.equals("suco")) {
                            numeroDeVendasSuco = quantidadeDoItem + numeroDeVendasSuco;
                        }
                        else if (itemEscolhido.equals("bolo")) {
                            numeroDeVendasBolo = quantidadeDoItem + numeroDeVendasBolo;
                        }
                        System.out.println(" voce escolheu: " + itemEscolhido);
                        System.out.println(" preco do produto: " + precoDoitem + " Reais ");
                        System.out.println(" quantidade do item escolhido: " + quantidadeDoItem);
                        System.out.println("preco atual: " + somaDaQuantidadeVezesPrecoDoitem);
                        System.out.println("preco total dos items: " + precoTotal + " Reais ");
                    }
                }

            }
            else if (opcaoDoMenu == 4) {
                System.out.println(" saindo...");
            }
            else if (opcaoDoMenu == 2) {
                String itemMaisVendido = "salgado";
                int quantidadeDoMaisVendido = numeroDeVendasSalgados;

                if (numeroDeVendasSuco > quantidadeDoMaisVendido) {
                    itemMaisVendido = "suco";
                    quantidadeDoMaisVendido = numeroDeVendasSuco;
                }
                if (numeroDeVendasBolo > quantidadeDoMaisVendido) {
                    itemMaisVendido = "bolo";
                    quantidadeDoMaisVendido = numeroDeVendasBolo;
                }
                if (quantidadeDoMaisVendido == 0) {
                    itemMaisVendido = "sem vendas";
                }
                System.out.println("===relatorio do sistema===");
                System.out.println("");
                System.out.println(" voce escolheu por ultimo: " + itemEscolhido);
                System.out.println(" preco do produto atual: " + precoDoitem + " Reais ");
                System.out.println(" quantidade do item escolhido atualmente: " + quantidadeDoItem);
                System.out.println("  total recebido no dia: " + totalDoDia + " Reais ");
                System.out.println("");
                System.out.println(" ===relatorio de vendas=== ");
                System.out.println(" numero de pedidos totais: " + numeroDePedidos);
                System.out.println(" numero de vendas do salgado " + numeroDeVendasSalgados);
                System.out.println(" numero de vendas do suco " + numeroDeVendasSuco);
                System.out.println(" numero de vendas do bolo " + numeroDeVendasBolo);
                System.out.println(" item mais vendido no dia: " + itemMaisVendido);
            }
            else if (opcaoDoMenu == 3) {

                if (precoTotal > 0) {
                    System.out.println("===fechamento de pedido===");
                    System.out.println(" ");
                    System.out.println(" o total do pedido ficou: " + precoTotal + " Reais ");
                    System.out.println(" ");
                    System.out.println("!!estamos com uma oferta para receber 10% de desconto" + System.lineSeparator() +
                            "se o senhor tiver a carteirinha da escola e o pedido for maior ou igual a 50 reais você está apto para a oferta!!");
                    System.out.println(" ");
                    System.out.println("o senhor possui a carteirinha escolar ? ");
                    System.out.println(" ");
                    System.out.println("sim ou não");
                    sc.nextLine();
                    carteirinha = sc.nextLine();

                    if (carteirinha.equals("sim") && precoTotal >= 50.0) {
                        descontoDaOferta = precoTotal * 0.10;
                        precoTotal = precoTotal - descontoDaOferta;
                        System.out.println(" o total do pedido com desconto ficou: " + precoTotal + "Reais");
                    }
                    else {
                        System.out.println(" você não atendeu os requesitos do desconto :(  ");
                        System.out.println("o total do pedido ficou " + precoTotal);
                    }
                    totalDoDia = totalDoDia + precoTotal;
                    precoTotal = 0;
                }
                else {
                    System.out.println("falta registrar o pedido :( " + System.lineSeparator() +
                            " volte para o menu e faça o seu pedido antes de fechar a conta!!");
                }
            }
            else {
                System.out.println(" opcao invalida");
            }
        }
    }
}

