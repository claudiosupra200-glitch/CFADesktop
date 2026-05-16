package Objeto;

public class ItensVenda {

    private int codigoItemVenda;
    private int codigoNotaVenda;
    private int codigoMedicamento;
    private int qtdMedicamento;
    private double valorUnitMedicamento;
    private double valorTotMedicamento;
    private String nomeMedicamento;

    public String getNomeMedicamento() {
        return nomeMedicamento;
    }

    public void setNomeMedicamento(String nomeMedicamento) {
        this.nomeMedicamento = nomeMedicamento;
    }

    public int getCodigoItemVenda() {
        return codigoItemVenda;
    }

    public void setCodigoItemVenda(int codigoItemVenda) {
        this.codigoItemVenda = codigoItemVenda;
    }

    public int getCodigoNotaVenda() {
        return codigoNotaVenda;
    }

    public void setCodigoNotaVenda(int codigoNotaVenda) {
        this.codigoNotaVenda = codigoNotaVenda;
    }

    public int getCodigoMedicamento() {
        return codigoMedicamento;
    }

    public void setCodigoMedicamento(int codigoMedicamento) {
        this.codigoMedicamento = codigoMedicamento;
    }

    public int getQtdMedicamento() {
        return qtdMedicamento;
    }

    public void setQtdMedicamento(int qtdMedicamento) {
        this.qtdMedicamento = qtdMedicamento;
    }

    public double getValorUnitMedicamento() {
        return valorUnitMedicamento;
    }

    public void setValorUnitMedicamento(double valorUnitMedicamento) {
        this.valorUnitMedicamento = valorUnitMedicamento;
    }

    public double getValorTotMedicamento() {
        return valorTotMedicamento;
    }

    public void setValorTotMedicamento(double valorTotMedicamento) {
        this.valorTotMedicamento = valorTotMedicamento;
    }
}
