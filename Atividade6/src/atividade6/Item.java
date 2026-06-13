/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividade6;

/**
 *
 * @author USUÁRIO
 */
public class Item {
    private Produto produto;
    private int quantidade;
    private double valorTotal;

    public Item(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        calcularValorTotal();
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        calcularValorTotal();
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        calcularValorTotal();
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void calcularValorTotal() {
        valorTotal = produto.getPreco() * quantidade;
    }

    public void mostrarItem() {
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Código: " + produto.getCodigo());
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Preço unitário: R$ %.2f%n", produto.getPreco());
        System.out.printf("Valor total do item: R$ %.2f%n", valorTotal);
        System.out.println("----------------------------");
    }
}
