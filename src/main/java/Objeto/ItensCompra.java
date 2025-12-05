/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objeto;

import Objeto.Medicamento;

/**
 *
 * @author claudio.ncjunior
 */
public class ItensCompra {
    
    private int idItemCompra;
    private int idCompra;
    private int idMedicamento;
    private int quantidade;
    private Double valorUnitario;
    private Double valorTotal;
    
    private Medicamento medicamento;

    /**
     * @return the idItemCompra
     */
    public int getIdItemCompra() {
        return idItemCompra;
    }

    /**
     * @param idItemCompra the idItemCompra to set
     */
    public void setIdItemCompra(int idItemCompra) {
        this.idItemCompra = idItemCompra;
    }

    /**
     * @return the idCompra
     */
    public int getIdCompra() {
        return idCompra;
    }

    /**
     * @param idCompra the idCompra to set
     */
    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    /**
     * @return the idMedicamento
     */
    public int getIdMedicamento() {
        return idMedicamento;
    }

    /**
     * @param idMedicamento the idMedicamento to set
     */
    public void setIdMedicamento(int idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    /**
     * @return the quantidade
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * @param quantidade the quantidade to set
     */
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    /**
     * @return the valorUnitario
     */
    public Double getValorUnitario() {
        return valorUnitario;
    }

    /**
     * @param valorUnitario the valorUnitario to set
     */
    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    /**
     * @return the valoTotal
     */
    public Double getValorTotal() {
        return valorTotal;
    }

    /**
     * @param valoTotal the valoTotal to set
     */
    public void setValorTotal(Double valoTotal) {
        this.valorTotal = valoTotal;
    }

    /**
     * @return the medicamento
     */
    public Medicamento getMedicamento() {
        return medicamento;
    }

    /**
     * @param medicamento the medicamento to set
     */
    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }
    
}
