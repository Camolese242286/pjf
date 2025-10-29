package com.example.produtos.dto;

import com.example.produtos.model.Produtos;

import lombok.Data;

@Data
public class ProdutoDto {


	private Long id;
	private String nome;
	private Float preco;
	private String desc;

	public ProdutoDto(Long id, String nome, Float preco) {
		super();
		this.id = id;
		this.nome = nome;
		this.preco = preco;
	}

	public ProdutoDto() {}
	
    public ProdutoDto(Produtos produto) {
        this.id = produto.getId();
        this.nome = produto.getNome();
        this.preco = produto.getPreco();
    }
}
