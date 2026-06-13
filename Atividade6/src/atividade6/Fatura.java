/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividade6;

/**
 *
 * @author USUÁRIO
 */
import java.util.ArrayList;

public class Fatura {
    private ArrayList<Item> itens;
    private double valorTotal;

    public Fatura() {
        itens = new ArrayList<>();
        valorTotal = 0;
    }

    public ArrayList<Item> getItens() {
        return itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void adicionarItem(Item item) {
        itens.add(item);
        calcularValorTotal();
    }

    public void calcularValorTotal() {
        valorTotal = 0;

        for (Item item : itens) {
            valorTotal += item.getValorTotal();
        }
    }

    public void mostrarFatura() {
        if (itens.size() == 0) {
            System.out.println("Nenhum produto foi comprado ainda.");
        } else {
            System.out.println("\n========== FATURA ==========");

            for (Item item : itens) {
                item.mostrarItem();
            }

            System.out.printf("Valor final da fatura: R$ %.2f%n", valorTotal);
            System.out.println("============================\n");
        }
    }
}
