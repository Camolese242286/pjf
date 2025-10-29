package com.example.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.produtos.model.Produtos;

public interface produtoRepository extends JpaRepository<Produtos, Long> {

}
