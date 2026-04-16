package com.loja.service;
 
import com.loja.exception.NotFoundException;
import com.loja.model.Cliente;
import com.loja.repository.ClienteRepository;
 
import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;
 
public class ClienteService {
 
    // Regex simples para validar e-mail
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
 
    private final ClienteRepository repository;
 
    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }
 
    public List<Cliente> listarTodos() throws SQLException {
        return repository.buscarTodos();
    }
 
    public Cliente buscarPorId(int id) throws SQLException {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new NotFoundException("Cliente", id));
    }
 
    public Cliente buscarPorEmail(String email) throws SQLException {
        return repository.buscarPorEmail(email)
                .orElseThrow(() -> new NotFoundException("Cliente com email " + email, 0));
    }
 
    public Cliente cadastrar(Cliente cliente) throws SQLException {
        validarCliente(cliente);
 
        // verifica se e-mail já está cadastrado
        if (repository.emailJaCadastrado(cliente.getEmail())) {
            throw new IllegalArgumentException("E-mail '" + cliente.getEmail() + "' já está em uso.");
        }
 
        return repository.salvar(cliente);
    }
 
    public Cliente atualizar(int id, Cliente cliente) throws SQLException {
        buscarPorId(id); // verifica se existe
        validarCliente(cliente);
        cliente.setId(id);
        return repository.atualizar(cliente);
    }
 
    public void remover(int id) throws SQLException {
        buscarPorId(id);
        repository.deletar(id);
    }
 
    private void validarCliente(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }
        if (cliente.getEmail() == null || !EMAIL_PATTERN.matcher(cliente.getEmail()).matches()) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
    }
}