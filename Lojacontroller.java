package com.loja.controller;
 
import com.loja.exception.EstoqueInsuficienteException;
import com.loja.exception.NotFoundException;
import com.loja.model.Cliente;
import com.loja.model.Produto;
import com.loja.repository.ClienteRepository;
import com.loja.repository.ConexaoBanco;
import com.loja.repository.ProdutoRepository;
import com.loja.service.ClienteService;
import com.loja.service.ProdutoService;
 
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
 
// Ponto de entrada da aplicação — simula chamadas de um sistema real
public class LojaController {
 
    public static void main(String[] args) {
 
        try {
            Connection connection = ConexaoBanco.getInstancia().getConnection();
 
            // inicializa repositórios e serviços
            ProdutoRepository produtoRepo = new ProdutoRepository(connection);
            ClienteRepository clienteRepo = new ClienteRepository(connection);
            ProdutoService produtoService = new ProdutoService(produtoRepo);
            ClienteService clienteService = new ClienteService(clienteRepo);
 
            System.out.println("===== LOJA DE PRODUTOS =====\n");
 
            // --- PRODUTOS ---
            System.out.println(">> Cadastrando produto...");
            Produto novoProduto = new Produto("Teclado USB", "Teclado padrão ABNT2", new BigDecimal("79.90"), 20, "Informática");
            Produto produtoSalvo = produtoService.cadastrar(novoProduto);
            System.out.println("Produto cadastrado: " + produtoSalvo);
 
            System.out.println("\n>> Listando todos os produtos:");
            List<Produto> produtos = produtoService.listarTodos();
            produtos.forEach(System.out::println);
 
            System.out.println("\n>> Dando baixa no estoque (venda de 3 unidades)...");
            produtoService.darBaixaNoEstoque(produtoSalvo.getId(), 3);
            System.out.println("Estoque atualizado com sucesso.");
 
            System.out.println("\n>> Produtos com estoque baixo:");
            List<Produto> estoqueBaixo = produtoService.listarEstoqueBaixo();
            estoqueBaixo.forEach(p -> System.out.println(p.getNome() + " — estoque: " + p.getEstoque()));
 
            // --- CLIENTES ---
            System.out.println("\n>> Cadastrando cliente...");
            Cliente novoCliente = new Cliente("João Silva", "joao@email.com", "(81) 99999-0000", "Recife");
            Cliente clienteSalvo = clienteService.cadastrar(novoCliente);
            System.out.println("Cliente cadastrado: " + clienteSalvo);
 
            System.out.println("\n>> Buscando cliente por ID...");
            Cliente encontrado = clienteService.buscarPorId(clienteSalvo.getId());
            System.out.println("Encontrado: " + encontrado);
 
            // --- TESTANDO EXCEÇÕES ---
            System.out.println("\n>> Tentando dar baixa além do estoque disponível...");
            try {
                produtoService.darBaixaNoEstoque(produtoSalvo.getId(), 9999);
            } catch (EstoqueInsuficienteException e) {
                System.out.println("ERRO ESPERADO: " + e.getMessage());
            }
 
            System.out.println("\n>> Tentando buscar produto inexistente...");
            try {
                produtoService.buscarPorId(99999);
            } catch (NotFoundException e) {
                System.out.println("ERRO ESPERADO: " + e.getMessage());
            }
 
            System.out.println("\n>> Tentando cadastrar cliente com e-mail duplicado...");
            try {
                clienteService.cadastrar(new Cliente("Outro Nome", "joao@email.com", "", ""));
            } catch (IllegalArgumentException e) {
                System.out.println("ERRO ESPERADO: " + e.getMessage());
            }
 
            System.out.println("\n===== FIM DA EXECUÇÃO =====");
            ConexaoBanco.getInstancia().fechar();
 
        } catch (SQLException e) {
            System.err.println("Erro de banco de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
 