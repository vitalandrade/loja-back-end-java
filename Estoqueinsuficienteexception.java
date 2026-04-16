package com.loja.exception;
 
// Exceção lançada quando o estoque é insuficiente para um pedido
public class EstoqueInsuficienteException extends RuntimeException {
 
    private final String produto;
    private final int estoqueDisponivel;
    private final int quantidadeSolicitada;
 
    public EstoqueInsuficienteException(String produto, int estoqueDisponivel, int quantidadeSolicitada) {
        super("Estoque insuficiente para o produto '" + produto + "'. " +
              "Disponível: " + estoqueDisponivel + " | Solicitado: " + quantidadeSolicitada);
        this.produto = produto;
        this.estoqueDisponivel = estoqueDisponivel;
        this.quantidadeSolicitada = quantidadeSolicitada;
    }
 
    public String getProduto() { return produto; }
    public int getEstoqueDisponivel() { return estoqueDisponivel; }
    public int getQuantidadeSolicitada() { return quantidadeSolicitada; }
}