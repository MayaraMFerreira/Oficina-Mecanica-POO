
package controller;

import dao.Pagamentodao;
import model.Pagamento;
import java.sql.SQLException;
import java.util.ArrayList;

public class PagamentoController {

    private Pagamentodao pagamentodao = new Pagamentodao();

    public void salvar(Pagamento pagamento) throws SQLException {
        pagamentodao.salvar(pagamento);
    }

    public ArrayList<Pagamento> listar() throws SQLException {
        return pagamentodao.listar();
    }
}
