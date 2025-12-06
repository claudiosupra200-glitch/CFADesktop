/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objeto;

/**
 *
 * @author arthur.mpenteado
 */
public class ItensVenda {
    public class ItensCompra {
    
    private int idItemVenda;
    private int idVenda;
    private int idMedicamento;
    private int quantidade;
    private Double valorUnitario;
    private Double valorTotal;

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
         * @return the idVenda
         */
        public int getIdVenda() {
            return idVenda;
        }

        /**
         * @param idVenda the idVenda to set
         */
        public void setIdVenda(int idVenda) {
            this.idVenda = idVenda;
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
         * @return the valorTotal
         */
        public Double getValorTotal() {
            return valorTotal;
        }

        /**
         * @param valorTotal the valorTotal to set
         */
        public void setValorTotal(Double valorTotal) {
            this.valorTotal = valorTotal;
        }

   
}

}
