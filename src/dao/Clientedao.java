package dao;

import lib.ConexaoBD;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Clientedao {

    public void salvar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO clientes (nome, cpf, telefone) VALUES (?, ?, ?)";

        try (Connection conexao = ConexaoBD.getConnection();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            // substitui ? ? ?
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getTelefone());

            stmt.executeUpdate();
        }
    }

    //

    public ArrayList<Cliente> listar() throws SQLException {
        // lista vazia q recebera os clientes no banco
        ArrayList<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) { // next() avança para o prox registro

                String nome = resultado.getString("nome");
                String cpf = resultado.getString("cpf");
                String telefone = resultado.getString("telefone");

                // obj cliente
                Cliente cliente = new Cliente(nome, cpf, telefone);
                // obj cliente add a lista
                clientes.add(cliente);
            }
        }

        return clientes;
    }

    //
    public void excluir(String cpf) throws SQLException {

        String sql = "DELETE FROM clientes WHERE cpf = ?";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);

            int linhasExcluidas = stmt.executeUpdate();

            if (linhasExcluidas == 0) {
                System.out.println("Cliente não encontrado.");
            } else {
                System.out.println("Cliente excluído com sucesso!");
            }
        }
    }
}
