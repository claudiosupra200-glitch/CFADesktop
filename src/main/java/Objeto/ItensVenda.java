/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objeto;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author arthur.mpenteado
 */
public class ItensVenda {
    private int idItemVenda;
    private Date datavenda;
    private Date dataEntrega;
    private BigDecimal totalNota;
    private String formaPagamento;

    /**
     * @return the idItemVenda
     */
    public int getIdItemVenda() {
        return idItemVenda;
    }

    /**
     * @param idItemVenda the idItemVenda to set
     */
    public void setIdItemVenda(int idItemVenda) {
        this.idItemVenda = idItemVenda;
    }

    /**
     * @return the datavenda
     */
    public Date getDatavenda() {
        return datavenda;
    }

    /**
     * @param datavenda the datavenda to set
     */
    public void setDatavenda(Date datavenda) {
        this.datavenda = datavenda;
    }

    /**
     * @return the dataEntrega
     */
    public Date getDataEntrega() {
        return dataEntrega;
    }

    /**
     * @param dataEntrega the dataEntrega to set
     */
    public void setDataEntrega(Date dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    /**
     * @return the totalNota
     */
    public BigDecimal getTotalNota() {
        return totalNota;
    }

    /**
     * @param totalNota the totalNota to set
     */
    public void setTotalNota(BigDecimal totalNota) {
        this.totalNota = totalNota;
    }

    /**
     * @return the formaPagamento
     */
    public String getFormaPagamento() {
        return formaPagamento;
    }

    /**
     * @param formaPagamento the formaPagamento to set
     */
    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
}
