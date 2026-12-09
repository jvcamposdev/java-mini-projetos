
import java.util.Scanner;
public class CantinaDaEscola {

    static void menuDaCantina() {
        System.out.println("====Menu da cantina====" + System.lineSeparator() +
                "1 - salgado - preco: R$ 6 " + System.lineSeparator() +
                "2 - suco - preco: R$ 4 " + System.lineSeparator() +
                "3 - bolo - preco: R$ 8 " );

    }
    static void menuDoSistema() {

        System.out.println ("====menu do refeitorio da escola==== " + System.lineSeparator() +
                "1- escolha dos items da cantina " + System.lineSeparator()+
                "2- relatorio do sistema " + System.lineSeparator() +
                "3- sair " );
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte opcaoDoMenu = 0;
        byte opcaoDaCantina = 0;
        String itemEscolhido = "";
        double precoDoitem = 0;
        int quantidadeDoItem = 0;
        double precoTotal = 0;
        int numeroDeVendas = 0;
        double somaDaQuantidadeVezesPrecoDoitem = 0;
        int numeroDeVendasSalgados = 0;
        int numeroDeVendasSuco = 0;
        int numeroDeVendasBolo = 0;



        while (opcaoDoMenu != 3) {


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

                        } else {
                            somaDaQuantidadeVezesPrecoDoitem = quantidadeDoItem * precoDoitem;
                            precoTotal = precoTotal + somaDaQuantidadeVezesPrecoDoitem;
                            numeroDeVendas++;


                            if (itemEscolhido.equals ("salgado")) {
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
                            System.out.println ("preco atual: " + somaDaQuantidadeVezesPrecoDoitem);
                            System.out.println(" preco total dos items: " + precoTotal + " Reais ");


                        }

                    }





            }


            else if (opcaoDoMenu == 3) {
                System.out.println(" saindo...");
            }
            else if (opcaoDoMenu == 2) {
                System.out.println ("===relatorio do sistema===");

                    System.out.println(" voce escolheu por ultimo: " + itemEscolhido);
                    System.out.println(" preco do produto atual: " + precoDoitem + " Reais ");
                    System.out.println(" quantidade do item escolhido atualmente: " + quantidadeDoItem);
                    System.out.println(" preco total dos items: " + precoTotal + " Reais ");
                    System.out.println ("");
                    System.out.println (" ===relatorio de vendas=== ");
                    System.out.println(" numero de vendas totais: " + numeroDeVendas);
                    System.out.println (" numero de vendas do salgado " + numeroDeVendasSalgados);
                    System.out.println (" numero de vendas do suco " + numeroDeVendasSuco);
                    System.out.println (" numero de vendas do bolo " + numeroDeVendasBolo);
                }



            else {
                System.out.println(" opcao invalida");
            }
        }


        }

    }

