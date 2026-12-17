package dao;

import lib.ConexaoBD;
import model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Servicodao {

    public void salvar(Servico servico) throws SQLException {

        String sql = "INSERT INTO servicos (descricao, valor, tipo, id_veiculo) " +
                "VALUES (?, ?, ?, (SELECT id FROM veiculos WHERE placa = ?))";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(
                     sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, servico.getDescricao());
            stmt.setDouble(2, servico.getValor());
            stmt.setString(3, servico.getTipo());
            stmt.setString(4, servico.getVeiculo().getPlaca());

            stmt.executeUpdate();

            try (ResultSet resultado = stmt.getGeneratedKeys()) {
                if (resultado.next()) {
                    servico.setId(resultado.getInt(1));
                }
            }
        }
    }

    //
    public ArrayList<Servico> listar() throws SQLException {
        ArrayList<Servico> servicos = new ArrayList<>();

        String sql = "SELECT s.descsricao, s.valor, s.tipo, " + "v.marca, v.modelo, v.placa, v.ano, " +  "c.nome, c.cpf, c.telefone " + "FROM servicos s " + "INNER JOIN veiculos v ON s.id_veiculo = v.id " + "INNER JOIN clientes c ON v.id_cliente = c.id";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(resultado.getString("nome"), resultado.getString("cpf"), resultado.getString("telefone")
                );

                Veiculo veiculo = new Veiculo(resultado.getString("marca"), resultado.getString("modelo"), resultado.getString("placa"), resultado.getInt("ano"), cliente
                );

                String descricao = resultado.getString("descricao");
                double valor = resultado.getDouble("valor");
                String tipo = resultado.getString("tipo");

                Servico servico;

                if ("Preventivo".equals(tipo)) {
                    servico = new ServicoPreventivo(descricao, valor, veiculo);
                } else {
                    servico = new ServicoCorretivo(descricao, valor, veiculo);
                }

                servicos.add(servico);
            }
        }

        return servicos;
    }
}
