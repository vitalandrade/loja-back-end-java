package com.loja.model;
 
import java.math.BigDecimal;
import java.time.LocalDateTime;
 
public class Produto {
 
    private int id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private int estoque;
    private String categoria;
    private LocalDateTime criadoEm;
 
    public Produto() {}
 
    public Produto(String nome, String descricao, BigDecimal preco, int estoque, String categoria) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
        this.categoria = categoria;
        this.criadoEm = LocalDateTime.now();
    }
 
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
 
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
 
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
 
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
 
    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }
 
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
 
    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }
 
    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', preco=" + preco + ", estoque=" + estoque + "}";
    }
}