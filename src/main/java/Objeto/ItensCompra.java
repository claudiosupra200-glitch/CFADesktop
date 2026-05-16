package Objeto;

public class ItensCompra {

    private int codigoItemCompra;
    private int codigoNotaCompra;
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

    public int getCodigoItemCompra() {
        return codigoItemCompra;
    }

    public void setCodigoItemCompra(int codigoItemCompra) {
        this.codigoItemCompra = codigoItemCompra;
    }

    public int getCodigoNotaCompra() {
        return codigoNotaCompra;
    }

    public void setCodigoNotaCompra(int codigoNotaCompra) {
        this.codigoNotaCompra = codigoNotaCompra;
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
