package controller;

import dao.Clientedao;
import model.Cliente;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteController {

    private Clientedao clientedao = new Clientedao();

    public void salvar(Cliente cliente) throws SQLException {
        clientedao.salvar(cliente);
    }

    public ArrayList<Cliente> listar() throws SQLException {
        return clientedao.listar();
    }

    public void excluir(String cpf) throws SQLException {
        clientedao.excluir(cpf);
    }
}
