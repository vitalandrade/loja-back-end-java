package com.loja.exception;
 
// Exceção lançada quando um recurso não é encontrado
public class NotFoundException extends RuntimeException {
 
    private final String recurso;
    private final int id;
 
    public NotFoundException(String recurso, int id) {
        super(recurso + " com id " + id + " não encontrado.");
        this.recurso = recurso;
        this.id = id;
    }
 
    public String getRecurso() { return recurso; }
    public int getId() { return id; }
}