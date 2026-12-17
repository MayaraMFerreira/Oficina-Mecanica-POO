
package view;

import java.util.Scanner;

public class SistemaView {

    private final Scanner teclado = new Scanner(System.in);

    public void menuPrincipal() {
        System.out.println("\n===== SISTEMA DE OFICINA =====");
        System.out.println("1 - Clientes");
        System.out.println("2 - Veículos");
        System.out.println("3 - Serviços");
        System.out.println("4 - Pagamentos");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public int getOpcao() {
        return teclado.nextInt();
    }

    public int menuClientes() {
        System.out.println("\n===== MENU DE CLIENTES =====");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Listar clientes");
        System.out.println("3 - Editar cliente");
        System.out.println("4 - Excluir cliente");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        return teclado.nextInt();
    }

    public int menuVeiculos() {
        System.out.println("\n===== MENU DE VEÍCULOS =====");
        System.out.println("1 - Cadastrar veículo");
        System.out.println("2 - Listar veículos");
        System.out.println("3 - Editar veículo");
        System.out.println("4 - Excluir veículo");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        return teclado.nextInt();
    }

    public int menuServicos() {
        System.out.println("\n===== MENU DE SERVIÇOS =====");
        System.out.println("1 - Cadastrar serviço");
        System.out.println("2 - Listar serviços");
        System.out.println("3 - Editar serviço");
        System.out.println("4 - Excluir serviço");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        return teclado.nextInt();
    }

    public int menuPagamentos() {
        System.out.println("\n===== MENU DE PAGAMENTOS =====");
        System.out.println("1 - Cadastrar pagamento");
        System.out.println("2 - Listar pagamentos");
        System.out.println("3 - Editar pagamento");
        System.out.println("4 - Excluir pagamento");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        return teclado.nextInt();
    }
}
