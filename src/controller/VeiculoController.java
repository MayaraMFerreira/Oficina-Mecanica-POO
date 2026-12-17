
package controller;

import dao.Veiculodao;
import model.Veiculo;
import java.sql.SQLException;
import java.util.ArrayList;

public class VeiculoController {

    private Veiculodao veiculodao = new Veiculodao();

    public void salvar(Veiculo veiculo) throws SQLException {
        veiculodao.salvar(veiculo);
    }

    public ArrayList<Veiculo> listar() throws SQLException {
        return veiculodao.listar();
    }
}
