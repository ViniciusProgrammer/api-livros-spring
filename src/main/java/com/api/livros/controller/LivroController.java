package com.api.livros.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.livros.entities.Livro;
import com.api.livros.services.LivroService;

@RestController
@RequestMapping("/livro") //localhost:8080/livro
public class LivroController {
	private final LivroService livroService;
	
	public LivroController(LivroService livroService) {
		this.livroService = livroService;
	}
	
	@GetMapping
	public List<Livro> buscarTodos() {
		return livroService.buscarTodosOsLivros();
	}
	
	@GetMapping("{id}")
	public Livro buscarPorId(@PathVariable Long id) {
		return livroService.buscarPorId(id).orElse(null);
	}
	
	@DeleteMapping("{id}")
	public void deletarLivro(@PathVariable Long id) {
		livroService.deletarLivro(id);
	}
	
	@PostMapping
	public Livro adicionarLivro(@RequestBody Livro livro) {
		return livroService.adicionarLivro(livro);
	}
	
	@PostMapping("{id}")
	public Livro atualizarLivro(@PathVariable Long id, @RequestBody Livro livroAtualizado) {
		return livroService.atualizarLivro(id, livroAtualizado);
	}
}
