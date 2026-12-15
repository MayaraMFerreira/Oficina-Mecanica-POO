import model.Cliente;

public class Veiculo {

    private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private Cliente cliente;

    public Veiculo(String marca, String modelo, String placa, int ano, Cliente cliente) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.cliente = cliente;
    }

    public String getPlaca() {
        return placa;
    }

    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Ano: " + ano);
        System.out.println("Proprietário: " + cliente.getNome());
    }
}
