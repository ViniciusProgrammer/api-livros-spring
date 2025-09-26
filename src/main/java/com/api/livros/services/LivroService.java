package com.api.livros.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.api.livros.entities.Livro;
import com.api.livros.repository.LivroRepository;

@Service
public class LivroService {
	private final LivroRepository livroRepository;
	
	public LivroService(LivroRepository livroRepository) {
		this.livroRepository = livroRepository;
	}
	
	public Livro adicionarLivro(Livro livro) {
		return livroRepository.save(livro);
	}
	
	public List<Livro> buscarTodosOsLivros() {
		return livroRepository.findAll();
	}
	
	public Optional<Livro> buscarPorId(Long id) {
		return livroRepository.findById(id);
	}
	
	public void deletarLivro(Long id) {
		livroRepository.deleteById(id); 
	}
	
	public Livro atualizarLivro(Long id, Livro livroAtualizado) {
		Livro livro = livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro Não encontrado com o ID: " + id));
		
		livro.setNome(livroAtualizado.getNome());
		livro.setAno(livroAtualizado.getAno());
		livro.setAutor(livroAtualizado.getAutor());
		livro.setPreco(livroAtualizado.getPreco());
		
		return livroRepository.save(livro);
	}
}
