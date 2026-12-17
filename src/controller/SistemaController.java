package controller;

import view.SistemaView;
import model.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaController {

    private SistemaView view = new SistemaView();

    private final Scanner teclado = new Scanner(System.in);

    private final ClienteController clienteController = new ClienteController();

    public void iniciar() throws SQLException {

        int opcao;

        do {
            view.menuPrincipal();
            opcao = lerOpcaoPrincipal();

            switch (opcao) {
                case 1:
                    menuClientes();
                    break;

                case 2:
                    controlarMenuVeiculos();
                    break;

                case 3:
                    controlarMenuServicos();
                    break;

                case 4:
                    controlarMenuPagamentos();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private int lerOpcaoPrincipal() {
        return view.getOpcao();
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine();
    }
    private void menuClientes() throws SQLException {
        int opcao;

        do {
            opcao = view.menuClientes();

            switch (opcao) {
                case 1:
                    Cliente cliente = new Cliente(
                            lerTexto("Nome: "),
                            lerTexto("CPF: "),
                            lerTexto("Telefone: ")
                    );
                    clienteController.salvar(cliente);
                    System.out.println("Cliente cadastrado!");
                    break;

                case 2:
                    ArrayList<Cliente> clientes = clienteController.listar();

                    for (Cliente c : clientes) {
                        System.out.println(
                                "Nome: " + c.getNome() +
                                        " | CPF: " + c.getCpf() +
                                        " | Telefone: " + c.getTelefone()
                        );
                    }
                    break;

                case 3:
                    String cpfAtual = lerTexto("CPF do cliente que deseja editar: ");

                    Cliente clienteEditado = new Cliente(
                            lerTexto("Novo nome: "),
                            lerTexto("Novo CPF: "),
                            lerTexto("Novo telefone: ")
                    );


                    System.out.println("Cliente atualizado!");
                    break;

                case 4:
                    String cpf = lerTexto("CPF do cliente que deseja excluir: ");
                    clienteController.excluir(cpf);
                    System.out.println("Solicitação de exclusão realizada!");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void controlarMenuVeiculos() {
        int opcao;
        do {
            opcao = view.menuVeiculos();
            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar veículo");
                    break;
                case 2:
                    System.out.println("Listar veículos");
                    break;
                case 3:
                    System.out.println("Editar veículo");
                    break;
                case 4:
                    System.out.println("Excluir veículo");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void controlarMenuServicos() {
        int opcao;
        do {
            opcao = view.menuServicos();
            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar serviço");
                    break;
                case 2:
                    System.out.println("Listar serviços");
                    break;
                case 3:
                    System.out.println("Editar serviço");
                    break;
                case 4:
                    System.out.println("Excluir serviço");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void controlarMenuPagamentos() {
        int opcao;
        do {
            opcao = view.menuPagamentos();
            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar pagamento");
                    break;
                case 2:
                    System.out.println("Listar pagamentos");
                    break;
                case 3:
                    System.out.println("Editar pagamento");
                    break;
                case 4:
                    System.out.println("Excluir pagamento");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}