package Objeto;

import java.sql.Date;
import java.sql.Timestamp;

public class Fornecedor {

    private int codigoFornecedor;
    private String nomeFornecedor;
    private String ieFornecedor;
    private String estadoFornecedor;
    private String cidadeFornecedor;
    private String cepFornecedor;
    private String numeroFornecedor;
    private String complementoFornecedor;
    private String ruaFornecedor;
    private String bairroFornecedor;
    private String cnpjFornecedor;
    private Date dataCadastroFornecedor;
    private String statusFornecedor;
    private String imagemFornecedor;
    private Timestamp dataExclusaoFornecedor;
    private String usuarioExclusaoFornecedor;
    private String justificativaExclusaoFornecedor;

    public int getCodigoFornecedor() {
        return codigoFornecedor;
    }

    public int getIdFornecedor() {
        return codigoFornecedor;
    }

    public void setCodigoFornecedor(int codigoFornecedor) {
        this.codigoFornecedor = codigoFornecedor;
    }

    public String getNomeFornecedor() {
        return nomeFornecedor;
    }

    public void setNomeFornecedor(String nomeFornecedor) {
        this.nomeFornecedor = nomeFornecedor;
    }

    public String getIeFornecedor() {
        return ieFornecedor;
    }

    public void setIeFornecedor(String ieFornecedor) {
        this.ieFornecedor = ieFornecedor;
    }

    public String getEstadoFornecedor() {
        return estadoFornecedor;
    }

    public void setEstadoFornecedor(String estadoFornecedor) {
        this.estadoFornecedor = estadoFornecedor;
    }

    public String getCidadeFornecedor() {
        return cidadeFornecedor;
    }

    public void setCidadeFornecedor(String cidadeFornecedor) {
        this.cidadeFornecedor = cidadeFornecedor;
    }

    public String getCepFornecedor() {
        return cepFornecedor;
    }

    public void setCepFornecedor(String cepFornecedor) {
        this.cepFornecedor = cepFornecedor;
    }

    public String getNumeroFornecedor() {
        return numeroFornecedor;
    }

    public void setNumeroFornecedor(String numeroFornecedor) {
        this.numeroFornecedor = numeroFornecedor;
    }

    public String getComplementoFornecedor() {
        return complementoFornecedor;
    }

    public void setComplementoFornecedor(String complementoFornecedor) {
        this.complementoFornecedor = complementoFornecedor;
    }

    public String getRuaFornecedor() {
        return ruaFornecedor;
    }

    public void setRuaFornecedor(String ruaFornecedor) {
        this.ruaFornecedor = ruaFornecedor;
    }

    public String getBairroFornecedor() {
        return bairroFornecedor;
    }

    public void setBairroFornecedor(String bairroFornecedor) {
        this.bairroFornecedor = bairroFornecedor;
    }

    public String getCnpjFornecedor() {
        return cnpjFornecedor;
    }

    public void setCnpjFornecedor(String cnpjFornecedor) {
        this.cnpjFornecedor = cnpjFornecedor;
    }

    public Date getDataCadastroFornecedor() {
        return dataCadastroFornecedor;
    }

    public void setDataCadastroFornecedor(Date dataCadastroFornecedor) {
        this.dataCadastroFornecedor = dataCadastroFornecedor;
    }

    public String getStatusFornecedor() {
        return statusFornecedor;
    }

    public void setStatusFornecedor(String statusFornecedor) {
        this.statusFornecedor = statusFornecedor;
    }

    public String getImagemFornecedor() {
        return imagemFornecedor;
    }

    public void setImagemFornecedor(String imagemFornecedor) {
        this.imagemFornecedor = imagemFornecedor;
    }

    public Timestamp getDataExclusaoFornecedor() {
        return dataExclusaoFornecedor;
    }

    public void setDataExclusaoFornecedor(Timestamp dataExclusaoFornecedor) {
        this.dataExclusaoFornecedor = dataExclusaoFornecedor;
    }

    public String getUsuarioExclusaoFornecedor() {
        return usuarioExclusaoFornecedor;
    }

    public void setUsuarioExclusaoFornecedor(String usuarioExclusaoFornecedor) {
        this.usuarioExclusaoFornecedor = usuarioExclusaoFornecedor;
    }

    public String getJustificativaExclusaoFornecedor() {
        return justificativaExclusaoFornecedor;
    }

    public void setJustificativaExclusaoFornecedor(String justificativaExclusaoFornecedor) {
        this.justificativaExclusaoFornecedor = justificativaExclusaoFornecedor;
    }

    @Override
    public String toString() {
        return nomeFornecedor;
    }
}
