package model;

public interface Servico {

    int getId();
    String getDescricao();
    double getValor();
    String getTipo();
    Veiculo getVeiculo();
    void setId(int id);
}
