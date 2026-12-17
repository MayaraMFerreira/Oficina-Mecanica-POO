package dao;

import lib.ConexaoBD;
import model.Cliente;
import model.Veiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Veiculodao {

    public void salvar(Veiculo veiculo) throws SQLException {

        String sql = "INSERT INTO veiculos (marca, modelo, placa, ano, id_cliente)" + "VALUES (?, ?, ?, ?, (SELECT id FROM clientes WHERE cpf = ?))";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, veiculo.getMarca());
            stmt.setString(2, veiculo.getModelo());
            stmt.setString(3, veiculo.getPlaca());
            stmt.setInt(4, veiculo.getAno());
            stmt.setString(5, veiculo.getCliente().getCpf());

            stmt.executeUpdate();
        }
    }

    //
    public ArrayList<Veiculo> listar() throws SQLException {

        ArrayList<Veiculo> veiculos = new ArrayList<>();

        String sql = "SELECT v.*, c.nome, c.cpf, c.telefone " + "FROM veiculos v " + "INNER JOIN clientes c ON v.id_cliente = c.id";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(resultado.getString("nome"), resultado.getString("cpf"), resultado.getString("telefone")
                );

                Veiculo veiculo = new Veiculo(resultado.getString("marca"), resultado.getString("modelo"), resultado.getString("placa"), resultado.getInt("ano"), cliente
                );

                veiculos.add(veiculo);
            }
        }

        return veiculos;

    }

    //
    public void excluir(String placa) throws SQLException {

        String sql = "DELETE FROM veiculos WHERE placa = ?";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, placa);

            int linhasExcluidas = stmt.executeUpdate();

            if (linhasExcluidas == 0) {
                System.out.println("Veículo não encontrado.");
            } else {
                System.out.println("Veículo excluído com sucesso!");
            }
        }
    }
}