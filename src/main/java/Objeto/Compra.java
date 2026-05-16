package Objeto;

import java.sql.Date;
import java.sql.Timestamp;

public class Compra {

    private int codigoNotaCompra;
    private Date dataCompra;
    private double totalCompra;
    private String statusCompra;
    private int codigoFornecedor;
    private String formaPagamento;
    private Timestamp dataExclusaoNotaCompra;
    private String usuarioExclusaoNotaCompra;
    private String justificativaExclusaoNotaCompra;
    private String nomeFornecedor;

    public String getNomeFornecedor() {
        return nomeFornecedor;
    }

    public void setNomeFornecedor(String nomeFornecedor) {
        this.nomeFornecedor = nomeFornecedor;
    }

    public int getCodigoNotaCompra() {
        return codigoNotaCompra;
    }

    public void setCodigoNotaCompra(int codigoNotaCompra) {
        this.codigoNotaCompra = codigoNotaCompra;
    }

    public Date getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(Date dataCompra) {
        this.dataCompra = dataCompra;
    }

    public double getTotalCompra() {
        return totalCompra;
    }

    public void setTotalCompra(double totalCompra) {
        this.totalCompra = totalCompra;
    }

    public String getStatusCompra() {
        return statusCompra;
    }

    public void setStatusCompra(String statusCompra) {
        this.statusCompra = statusCompra;
    }

    public int getCodigoFornecedor() {
        return codigoFornecedor;
    }

    public void setCodigoFornecedor(int codigoFornecedor) {
        this.codigoFornecedor = codigoFornecedor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Timestamp getDataExclusaoNotaCompra() {
        return dataExclusaoNotaCompra;
    }

    public void setDataExclusaoNotaCompra(Timestamp dataExclusaoNotaCompra) {
        this.dataExclusaoNotaCompra = dataExclusaoNotaCompra;
    }

    public String getUsuarioExclusaoNotaCompra() {
        return usuarioExclusaoNotaCompra;
    }

    public void setUsuarioExclusaoNotaCompra(String usuarioExclusaoNotaCompra) {
        this.usuarioExclusaoNotaCompra = usuarioExclusaoNotaCompra;
    }

    public String getJustificativaExclusaoNotaCompra() {
        return justificativaExclusaoNotaCompra;
    }

    public void setJustificativaExclusaoNotaCompra(String justificativaExclusaoNotaCompra) {
        this.justificativaExclusaoNotaCompra = justificativaExclusaoNotaCompra;
    }
}
