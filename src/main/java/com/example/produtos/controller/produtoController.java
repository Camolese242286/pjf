package com.example.produtos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.produtos.dto.ProdutoDto;
import com.example.produtos.model.Produtos;
import com.example.produtos.service.ProdutoService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/pro")
@AllArgsConstructor
@CrossOrigin("localhost:3000")
public class produtoController {

	private ProdutoService service;
	
	
	@GetMapping
	public List<ProdutoDto> listar() {
		
	return	service.listarTodos();
	}
	
	
	@GetMapping("/{id}")
	public ProdutoDto BPI(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	@PostMapping
	public ProdutoDto salvar(@RequestBody ProdutoDto dto) {

	return service.salvar(dto);
	
	}
	@PutMapping("/{id}")
	public ProdutoDto atualizar(@PathVariable Long id,@RequestBody ProdutoDto dto) {
		return service.atualizar(id, dto);
	}
	
	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
	
}