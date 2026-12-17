package model;

import java.time.LocalDate;

public class Pagamento {

    private int id;
    private double valor;
    private LocalDate data;
    private String formaPagamento;
    private Servico servico;

    public Pagamento(double valor, LocalDate data, String formaPagamento, Servico servico) {
        this.valor = valor;
        this.data = data;
        this.formaPagamento = formaPagamento;
        this.servico = servico;
    }

    public int getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }
}
