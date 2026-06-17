/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projeto;

/**
 *
 * @author Junior
 */
public class Projeto {

    public static void main(String[] args) {
       ProdutoController controller = new ProdutoController();

        controller.cadastrarProduto("Notebook", 3500.00);
        controller.cadastrarProduto("Mouse", 120.00);
        controller.cadastrarProduto("Teclado", 200.00);

        System.out.println("Lista de Produtos:");
        controller.listarProdutos();
    }
}