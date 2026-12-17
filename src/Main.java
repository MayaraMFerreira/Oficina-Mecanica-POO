import dao.Clientedao;
import model.Cliente;

import java.sql.SQLException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Clientedao clientedao = new Clientedao();

        try {

            Cliente cliente = new Cliente("João", "12345678900", "85999999999");

            clientedao.salvar(cliente);

            System.out.println("Cliente cadastrado!");

            ArrayList<Cliente> clientes = clientedao.listar();

            for (Cliente c : clientes) {
                System.out.println("Nome: " + c.getNome());
                System.out.println("CPF: " + c.getCpf());
                System.out.println("Telefone: " + c.getTelefone());
                System.out.println();
            }
        } catch (SQLException e) {

            System.out.println("ERRO: " + e.getMessage());
        }
    }
}