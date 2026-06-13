/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade6;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author USUÁRIO
 */
public class Atividade6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        ArrayList<Produto> produtos = new ArrayList<>();
        Fatura fatura = new Fatura();

        produtos.add(new Produto("Mouse", 1, 50.00));
        produtos.add(new Produto("Teclado", 2, 120.00));
        produtos.add(new Produto("Headset", 3, 150.00));

        int opcao;

        do {
            System.out.println("========== MENU ==========");
            System.out.println("1 - Comprar");
            System.out.println("2 - Ver Fatura");
            System.out.println("3 - Encerrar Programa");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    comprar(produtos, fatura, entrada);
                    break;

                case 2:
                    fatura.mostrarFatura();
                    break;

                case 3:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }

        } while (opcao != 3);

        entrada.close();
    }

    public static void comprar(ArrayList<Produto> produtos, Fatura fatura, Scanner entrada) {
        System.out.println("\n===== PRODUTOS DISPONÍVEIS =====");

        for (Produto produto : produtos) {
            produto.mostrarProduto();
        }

        System.out.print("Digite o código do produto desejado: ");
        int codigo = entrada.nextInt();

        Produto produtoEscolhido = buscarProduto(produtos, codigo);

        if (produtoEscolhido == null) {
            System.out.println("Produto não encontrado.\n");
        } else {
            System.out.print("Digite a quantidade desejada: ");
            int quantidade = entrada.nextInt();

            if (quantidade <= 0) {
                System.out.println("Quantidade inválida.\n");
            } else {
                Item item = new Item(produtoEscolhido, quantidade);
                fatura.adicionarItem(item);

                System.out.println("Produto comprado com sucesso!\n");
            }
        }
    }

    public static Produto buscarProduto(ArrayList<Produto> produtos, int codigo) {
        for (Produto produto : produtos) {
            if (produto.getCodigo() == codigo) {
                return produto;
            }
        }

        return null;
    }
}
