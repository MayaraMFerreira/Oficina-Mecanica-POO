package dao;

import lib.ConexaoBD;
import model.Pagamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Pagamentodao {

    public void salvar(Pagamento pagamento) throws SQLException {

        String sql = "INSERT INTO pagamentos " + " (valor, data, forma_pagamento, id_servico)" + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDouble(1, pagamento.getValor());
            stmt.setDate(2, java.sql.Date.valueOf(pagamento.getData()));
            stmt.setString(3, pagamento.getFormaPagamento());
            stmt.setInt(4, pagamento.getServico().getId());

            stmt.executeUpdate();
        }
    }

    //
    public ArrayList<Pagamento> listar() throws SQLException {

        ArrayList<Pagamento> pagamentos = new ArrayList<>();

        String sql = "SELECT p.valor, p.data, p.forma_pagamento, " +
                "s.descricao, s.valor AS valor_servico, s.tipo, " +
                "v.marca, v.modelo, v.placa, v.ano, " +
                "c.nome, c.cpf, c.telefone " +
                "FROM pagamentos p " +
                "INNER JOIN servicos s ON p.id_servico = s.id " +
                "INNER JOIN veiculos v ON s.id_veiculo = v.id " +
                "INNER JOIN clientes c ON v.id_cliente = c.id";

        try (Connection conexao = ConexaoBD.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                model.Cliente cliente = new model.Cliente(
                        resultado.getString("nome"),
                        resultado.getString("cpf"),
                        resultado.getString("telefone")
                );

                model.Veiculo veiculo = new model.Veiculo(
                        resultado.getString("marca"),
                        resultado.getString("modelo"),
                        resultado.getString("placa"),
                        resultado.getInt("ano"),
                        cliente
                );

                String tipo = resultado.getString("tipo");
                String descricao = resultado.getString("descricao");
                double valorServico = resultado.getDouble("valor_servico");

                model.Servico servico;


                if ("Preventivo".equals(tipo)) {
                    servico = new model.ServicoPreventivo(
                            descricao, valorServico, veiculo);
                } else {
                    servico = new model.ServicoCorretivo(
                            descricao, valorServico, veiculo);
                }

                Pagamento pagamento = new Pagamento(
                        resultado.getDouble("valor"),
                        resultado.getDate("data").toLocalDate(),
                        resultado.getString("forma_pagamento"),
                        servico
                );

                pagamentos.add(pagamento);
            }
        }

        return pagamentos;
    }
}
