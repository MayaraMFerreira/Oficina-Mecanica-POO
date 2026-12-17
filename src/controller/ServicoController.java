
package controller;

import dao.Servicodao;
import model.Servico;
import java.sql.SQLException;
import java.util.ArrayList;

public class ServicoController {

    private Servicodao servicodao = new Servicodao();

    public void salvar(Servico servico) throws SQLException {
        servicodao.salvar(servico);
    }

    public ArrayList<Servico> listar() throws SQLException {
        return servicodao.listar();
    }
}
