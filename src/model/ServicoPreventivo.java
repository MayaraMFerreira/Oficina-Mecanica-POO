package model;

public class ServicoPreventivo implements Servico{

    private String descricao;
    private double valor;
    private int id;
    private Veiculo veiculo;

    public ServicoPreventivo(String descricao, double valor, Veiculo veiculo) {
        this.descricao = descricao;
        this.valor = valor;
        this.veiculo = veiculo;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getValor() {
        return valor;
    }

    @Override
    public String getTipo() {
        return "Preventivo";
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }
}
