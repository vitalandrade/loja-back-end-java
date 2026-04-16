package com.loja.repository;
 
import com.loja.exception.NotFoundException;
import com.loja.model.Cliente;
 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
 
public class ClienteRepository {
 
    private final Connection connection;
 
    public ClienteRepository(Connection connection) {
        this.connection = connection;
    }
 
    public List<Cliente> buscarTodos() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY nome";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
 
            while (rs.next()) {
                clientes.add(mapearCliente(rs));
            }
        }
        return clientes;
    }
 
    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE id = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return Optional.of(mapearCliente(rs));
            }
        }
        return Optional.empty();
    }
 
    public Optional<Cliente> buscarPorEmail(String email) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE email = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return Optional.of(mapearCliente(rs));
            }
        }
        return Optional.empty();
    }
 
    public boolean emailJaCadastrado(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM clientes WHERE email = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
 
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
 
    public Cliente salvar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nome, email, telefone, cidade) VALUES (?, ?, ?, ?)";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getCidade());
            stmt.executeUpdate();
 
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) cliente.setId(keys.getInt(1));
            }
        }
        return cliente;
    }
 
    public Cliente atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nome=?, email=?, telefone=?, cidade=? WHERE id=?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getCidade());
            stmt.setInt(5, cliente.getId());
 
            int linhas = stmt.executeUpdate();
            if (linhas == 0) throw new NotFoundException("Cliente", cliente.getId());
        }
        return cliente;
    }
 
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas == 0) throw new NotFoundException("Cliente", id);
        }
    }
 
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setId(rs.getInt("id"));
        c.setNome(rs.getString("nome"));
        c.setEmail(rs.getString("email"));
        c.setTelefone(rs.getString("telefone"));
        c.setCidade(rs.getString("cidade"));
        return c;
    }
}