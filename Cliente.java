package com.loja.model;
 
import java.time.LocalDateTime;
 
public class Cliente {
 
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String cidade;
    private LocalDateTime criadoEm;
 
    public Cliente() {}
 
    public Cliente(String nome, String email, String telefone, String cidade) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;
        this.criadoEm = LocalDateTime.now();
    }
 
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
 
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
 
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
 
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
 
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
 
    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }
 
    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nome='" + nome + "', email='" + email + "'}";
    }
}
 