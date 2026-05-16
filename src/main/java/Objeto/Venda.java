package Objeto;

import java.sql.Date;
import java.sql.Timestamp;

public class Venda {

    private int codigoNotaVenda;
    private Date dataVenda;
    private double totalVenda;
    private String statusVenda;
    private int codigoDrogaria;
    private String formaPagamento;
    private Timestamp dataExclusaoNotaVenda;
    private String usuarioExclusaoNotaVenda;
    private String justificativaExclusaoNotaVenda;
    private String nomeDrogaria;

    public String getNomeDrogaria() {
        return nomeDrogaria;
    }

    public void setNomeDrogaria(String nomeDrogaria) {
        this.nomeDrogaria = nomeDrogaria;
    }

    public int getCodigoNotaVenda() {
        return codigoNotaVenda;
    }

    public void setCodigoNotaVenda(int codigoNotaVenda) {
        this.codigoNotaVenda = codigoNotaVenda;
    }

    public Date getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(Date dataVenda) {
        this.dataVenda = dataVenda;
    }

    public double getTotalVenda() {
        return totalVenda;
    }

    public void setTotalVenda(double totalVenda) {
        this.totalVenda = totalVenda;
    }

    public String getStatusVenda() {
        return statusVenda;
    }

    public void setStatusVenda(String statusVenda) {
        this.statusVenda = statusVenda;
    }

    public int getCodigoDrogaria() {
        return codigoDrogaria;
    }

    public void setCodigoDrogaria(int codigoDrogaria) {
        this.codigoDrogaria = codigoDrogaria;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public void setFormaPagamentoVenda(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Timestamp getDataExclusaoNotaVenda() {
        return dataExclusaoNotaVenda;
    }

    public void setDataExclusaoNotaVenda(Timestamp dataExclusaoNotaVenda) {
        this.dataExclusaoNotaVenda = dataExclusaoNotaVenda;
    }

    public String getUsuarioExclusaoNotaVenda() {
        return usuarioExclusaoNotaVenda;
    }

    public void setUsuarioExclusaoNotaVenda(String usuarioExclusaoNotaVenda) {
        this.usuarioExclusaoNotaVenda = usuarioExclusaoNotaVenda;
    }

    public String getJustificativaExclusaoNotaVenda() {
        return justificativaExclusaoNotaVenda;
    }

    public void setJustificativaExclusaoNotaVenda(String justificativaExclusaoNotaVenda) {
        this.justificativaExclusaoNotaVenda = justificativaExclusaoNotaVenda;
    }
}
