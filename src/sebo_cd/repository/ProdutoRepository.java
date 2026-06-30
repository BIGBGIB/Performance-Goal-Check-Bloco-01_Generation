package sebo_cd.repository;

import sebo_cd.model.Produto;

public interface ProdutoRepository {
	
	//CRUD	
	
public void listarTodosOsProdutos();
public void criarProduto(Produto produto);
public void consultarProdutoPorId(int id);
public void atualizarProduto(Produto produto);
public void deletarProduto(int id);

// Métodos Extras
public void listarPorGenero(int genero);
public void listarPorEstado(int estado);

}
