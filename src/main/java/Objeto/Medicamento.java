package Objeto;

import java.sql.Date;
import java.sql.Timestamp;

public class Medicamento {

    private int codigoMedicamento;
    private String descricaoMedicamento;
    private String nomeMedicamento;
    private int codigoCatalogoMedicamento;
    private Date dataUltimaCompra;
    private Date dataUltimaVenda;
    private int qtdEstoque;
    private double valorCompra;
    private double valorVenda;
    private Date dataCadastroMedicamento;
    private String statusMedicamento;
    private String imagemMedicamento;
    private Timestamp dataExclusaoMedicamento;
    private String usuarioExclusaoMedicamento;
    private String justificativaExclusaoMedicamento;

    public int getCodigoMedicamento() {
        return codigoMedicamento;
    }

    public void setCodigoMedicamento(int codigoMedicamento) {
        this.codigoMedicamento = codigoMedicamento;
    }

    public String getDescricaoMedicamento() {
        return descricaoMedicamento;
    }

    public void setDescricaoMedicamento(String descricaoMedicamento) {
        this.descricaoMedicamento = descricaoMedicamento;
    }

    public String getNomeMedicamento() {
        return nomeMedicamento;
    }

    public void setNomeMedicamento(String nomeMedicamento) {
        this.nomeMedicamento = nomeMedicamento;
    }

    public int getCodigoCatalogoMedicamento() {
        return codigoCatalogoMedicamento;
    }

    public void setCodigoCatalogoMedicamento(int codigoCatalogoMedicamento) {
        this.codigoCatalogoMedicamento = codigoCatalogoMedicamento;
    }

    public Date getDataUltimaCompra() {
        return dataUltimaCompra;
    }

    public void setDataUltimaCompra(Date dataUltimaCompra) {
        this.dataUltimaCompra = dataUltimaCompra;
    }

    public Date getDataUltimaCompraMedicamento() {
        return dataUltimaCompra;
    }

    public void setDataUltimaCompraMedicamento(Date dataUltimaCompra) {
        this.dataUltimaCompra = dataUltimaCompra;
    }

    public Date getDataUltimaVenda() {
        return dataUltimaVenda;
    }

    public void setDataUltimaVenda(Date dataUltimaVenda) {
        this.dataUltimaVenda = dataUltimaVenda;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque) {
        this.qtdEstoque = qtdEstoque;
    }

    public int getQtdEstoqueMedicamento() {
        return qtdEstoque;
    }

    public void setQtdEstoqueMedicamento(int qtdEstoque) {
        this.qtdEstoque = qtdEstoque;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public double getValorCustoMedicamento() {
        return valorCompra;
    }

    public void setValorCustoMedicamento(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public double getValorVendaMedicamento() {
        return valorVenda;
    }

    public void setValorVendaMedicamento(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public Date getDataCadastroMedicamento() {
        return dataCadastroMedicamento;
    }

    public void setDataCadastroMedicamento(Date dataCadastroMedicamento) {
        this.dataCadastroMedicamento = dataCadastroMedicamento;
    }

    public String getStatusMedicamento() {
        return statusMedicamento;
    }

    public void setStatusMedicamento(String statusMedicamento) {
        this.statusMedicamento = statusMedicamento;
    }

    public String getImagemMedicamento() {
        return imagemMedicamento;
    }

    public void setImagemMedicamento(String imagemMedicamento) {
        this.imagemMedicamento = imagemMedicamento;
    }

    public Timestamp getDataExclusaoMedicamento() {
        return dataExclusaoMedicamento;
    }

    public void setDataExclusaoMedicamento(Timestamp dataExclusaoMedicamento) {
        this.dataExclusaoMedicamento = dataExclusaoMedicamento;
    }

    public String getUsuarioExclusaoMedicamento() {
        return usuarioExclusaoMedicamento;
    }

    public void setUsuarioExclusaoMedicamento(String usuarioExclusaoMedicamento) {
        this.usuarioExclusaoMedicamento = usuarioExclusaoMedicamento;
    }

    public String getJustificativaExclusaoMedicamento() {
        return justificativaExclusaoMedicamento;
    }

    public void setJustificativaExclusaoMedicamento(String justificativaExclusaoMedicamento) {
        this.justificativaExclusaoMedicamento = justificativaExclusaoMedicamento;
    }

    // Aliases para compatibilidade com UI
    public void setCodigoFornecedor(int codigoFornecedor) {
        this.codigoCatalogoMedicamento = codigoFornecedor;
    }

    public int getFornecedor() {
        return this.codigoCatalogoMedicamento;
    }

    @Override
    public String toString() {
        return nomeMedicamento;
    }
}
