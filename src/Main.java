import controller.SistemaController;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {

        SistemaController sistema = new SistemaController();

        sistema.iniciar();
    }
}
