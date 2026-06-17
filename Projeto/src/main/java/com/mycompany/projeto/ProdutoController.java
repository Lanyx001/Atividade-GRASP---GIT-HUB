/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projeto;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Junior
 */
public class ProdutoController {

    private List<Produto> produtos;

    public ProdutoController() {
        produtos = new ArrayList<>();
    }

    public void cadastrarProduto(String nome, double preco) {

        // Creator: o Controller cria o objeto Produto.
        Produto produto = new Produto(nome, preco);

        produtos.add(produto);
    }

    public void listarProdutos() {
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}