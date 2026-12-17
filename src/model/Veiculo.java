package model;

public class Veiculo {

    private int id;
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

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public int getAno() {
        return ano;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
