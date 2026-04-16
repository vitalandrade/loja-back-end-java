package com.loja.service;
 
import com.loja.exception.EstoqueInsuficienteException;
import com.loja.exception.NotFoundException;
import com.loja.model.Produto;
import com.loja.repository.ProdutoRepository;
 
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
 
// Camada de negócio — valida regras antes de chamar o repositório
public class ProdutoService {
 
    private static final int LIMITE_ESTOQUE_BAIXO = 5;
 
    private final ProdutoRepository repository;
 
    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }
 
    // Lista todos os produtos
    public List<Produto> listarTodos() throws SQLException {
        return repository.buscarTodos();
    }
 
    // Busca produto por ID — lança exceção se não encontrar
    public Produto buscarPorId(int id) throws SQLException {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new NotFoundException("Produto", id));
    }
 
    // Lista produtos de uma categoria
    public List<Produto> listarPorCategoria(String categoria) throws SQLException {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("A categoria não pode ser vazia.");
        }
        return repository.buscarPorCategoria(categoria);
    }
 
    // Lista produtos com estoque baixo
    public List<Produto> listarEstoqueBaixo() throws SQLException {
        return repository.buscarEstoqueBaixo(LIMITE_ESTOQUE_BAIXO);
    }
 
    // Cadastra um novo produto com validações
    public Produto cadastrar(Produto produto) throws SQLException {
        validarProduto(produto);
        return repository.salvar(produto);
    }
 
    // Atualiza um produto existente
    public Produto atualizar(int id, Produto produto) throws SQLException {
        // verifica se existe antes de atualizar
        buscarPorId(id);
        validarProduto(produto);
        produto.setId(id);
        return repository.atualizar(produto);
    }
 
    // Subtrai quantidade do estoque ao realizar uma venda
    public void darBaixaNoEstoque(int produtoId, int quantidade) throws SQLException {
        Produto produto = buscarPorId(produtoId);
 
        if (produto.getEstoque() < quantidade) {
            throw new EstoqueInsuficienteException(
                produto.getNome(),
                produto.getEstoque(),
                quantidade
            );
        }
 
        int novoEstoque = produto.getEstoque() - quantidade;
        repository.atualizarEstoque(produtoId, novoEstoque);
    }
 
    // Adiciona quantidade ao estoque (reposição)
    public void reporEstoque(int produtoId, int quantidade) throws SQLException {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade para repor deve ser maior que zero.");
        }
        Produto produto = buscarPorId(produtoId);
        int novoEstoque = produto.getEstoque() + quantidade;
        repository.atualizarEstoque(produtoId, novoEstoque);
    }
 
    // Remove um produto
    public void remover(int id) throws SQLException {
        buscarPorId(id); // garante que existe
        repository.deletar(id);
    }
 
    // Valida os campos obrigatórios do produto
    private void validarProduto(Produto produto) {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        if (produto.getEstoque() < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo.");
        }
    }
}