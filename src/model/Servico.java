package model;

public class Servico {

    private String descricao;
    private double valor;
    private Veiculo veiculo;

    public Servico(String descricao, double valor, Veiculo veiculo) {
        this.descricao = descricao;
        this.valor = valor;
        this.veiculo = veiculo;
    }

    public double getValor() {return valor;}

    public Veiculo getVeiculo() { return veiculo; }

    public void exibirDados() {
        System.out.println("Serviço: " + descricao);
        System.out.println("Valor: " + valor);
        System.out.println("Veiculo: " + veiculo.getPlaca());
    }
}
