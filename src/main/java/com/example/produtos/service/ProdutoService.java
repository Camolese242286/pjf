package com.example.produtos.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.produtos.dto.ProdutoDto;
import com.example.produtos.model.Produtos;
import com.example.produtos.repository.produtoRepository;


import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProdutoService {

	private produtoRepository repository;
	
	
    public List<ProdutoDto> listarTodos() {
        return repository.findAll()
                .stream()
                .map(ProdutoDto::new)
                .collect(Collectors.toList());
    }

    
    public ProdutoDto salvar( ProdutoDto dto) {
    	Produtos pr= new Produtos();
    	
    	pr.setNome(dto.getNome());
    	pr.setPreco(dto.getPreco());
    	
    	
    	return new ProdutoDto (repository.save(pr));
    }
    
    
    public ProdutoDto atualizar(Long id,ProdutoDto dto) {
    	
    	Produtos pr= repository.findById(id).orElseThrow();
    	
    
    	pr.setNome(dto.getNome());
    	pr.setPreco(dto.getPreco());
    	
    	return new ProdutoDto(repository.save(pr));
    }
    
    
    public ProdutoDto buscarPorId(Long id ) {
    	Produtos pr =repository.findById(id).orElseThrow(() -> new RuntimeException("produto não encotrado com id: "+id));
 
    return new ProdutoDto(pr);
    
    }
    
    
public void deletar(Long id) {
	repository.deleteById(id);
}
}