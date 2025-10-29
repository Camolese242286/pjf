package com.example.produtos.model;

import com.example.produtos.dto.ProdutoDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Produtos {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	private String nome;
	private Float preco;
	private String desc;
	
	public Produtos(ProdutoDto dto) {
		super();
		this.id = id;
		this.nome = nome;
		this.preco = preco;
	}
	
	
	public Produtos() {}
}
