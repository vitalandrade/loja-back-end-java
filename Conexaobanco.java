package com.loja.repository;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
 
// Gerencia a conexão com o banco de dados (Singleton)
public class ConexaoBanco {
 
    // Altere as configurações abaixo para o seu banco
    private static final String URL      = "jdbc:mysql://localhost:3306/loja_produtos";
    private static final String USUARIO  = "root";
    private static final String SENHA    = "sua_senha_aqui";
 
    private static ConexaoBanco instancia;
    private Connection connection;
 
    // Construtor privado — impede criar instâncias diretamente
    private ConexaoBanco() throws SQLException {
        this.connection = DriverManager.getConnection(URL, USUARIO, SENHA);
    }
 
    // Retorna sempre a mesma instância (padrão Singleton)
    public static ConexaoBanco getInstancia() throws SQLException {
        if (instancia == null || instancia.connection.isClosed()) {
            instancia = new ConexaoBanco();
        }
        return instancia;
    }
 
    public Connection getConnection() {
        return connection;
    }
 
    public void fechar() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}