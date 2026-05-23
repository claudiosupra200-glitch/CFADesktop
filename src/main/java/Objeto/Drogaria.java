package Objeto;

import java.sql.Date;
import java.sql.Timestamp;

public class Drogaria {

    private int codigoDrogaria;
    private String nomeDrogaria;
    private String ieDrogaria;
    private String estadoDrogaria;
    private String cidadeDrogaria;
    private String cepDrogaria;
    private String numeroDrogaria;
    private String complementoDrogaria;
    private String ruaDrogaria;
    private String bairroDrogaria;
    private String cnpjDrogaria;
    private Date dataCadastroDrogaria;
    private String statusDrogaria;
    private String imagemDrogaria;
    private Timestamp dataExclusaoDrogaria;
    private String usuarioExclusaoDrogaria;
    private String justificativaExclusaoDrogaria;

    public int getCodigoDrogaria() {
        return codigoDrogaria;
    }

    public void setCodigoDrogaria(int codigoDrogaria) {
        this.codigoDrogaria = codigoDrogaria;
    }

    public String getNomeDrogaria() {
        return nomeDrogaria;
    }

    public void setNomeDrogaria(String nomeDrogaria) {
        this.nomeDrogaria = nomeDrogaria;
    }

    public String getIeDrogaria() {
        return ieDrogaria;
    }

    public void setIeDrogaria(String ieDrogaria) {
        this.ieDrogaria = ieDrogaria;
    }

    public String getEstadoDrogaria() {
        return estadoDrogaria;
    }

    public void setEstadoDrogaria(String estadoDrogaria) {
        this.estadoDrogaria = estadoDrogaria;
    }

    public String getCidadeDrogaria() {
        return cidadeDrogaria;
    }

    public void setCidadeDrogaria(String cidadeDrogaria) {
        this.cidadeDrogaria = cidadeDrogaria;
    }

    public String getCepDrogaria() {
        return cepDrogaria;
    }

    public void setCepDrogaria(String cepDrogaria) {
        this.cepDrogaria = cepDrogaria;
    }

    public String getNumeroDrogaria() {
        return numeroDrogaria;
    }

    public void setNumeroDrogaria(String numeroDrogaria) {
        this.numeroDrogaria = numeroDrogaria;
    }

    public String getComplementoDrogaria() {
        return complementoDrogaria;
    }

    public void setComplementoDrogaria(String complementoDrogaria) {
        this.complementoDrogaria = complementoDrogaria;
    }

    public String getRuaDrogaria() {
        return ruaDrogaria;
    }

    public void setRuaDrogaria(String ruaDrogaria) {
        this.ruaDrogaria = ruaDrogaria;
    }

    public String getBairroDrogaria() {
        return bairroDrogaria;
    }

    public void setBairroDrogaria(String bairroDrogaria) {
        this.bairroDrogaria = bairroDrogaria;
    }

    public String getCnpjDrogaria() {
        return cnpjDrogaria;
    }

    public void setCnpjDrogaria(String cnpjDrogaria) {
        this.cnpjDrogaria = cnpjDrogaria;
    }

    public Date getDataCadastroDrogaria() {
        return dataCadastroDrogaria;
    }

    public void setDataCadastroDrogaria(Date dataCadastroDrogaria) {
        this.dataCadastroDrogaria = dataCadastroDrogaria;
    }

    public String getStatusDrogaria() {
        return statusDrogaria;
    }

    public void setStatusDrogaria(String statusDrogaria) {
        this.statusDrogaria = statusDrogaria;
    }

    public String getImagemDrogaria() {
        return imagemDrogaria;
    }

    public void setImagemDrogaria(String imagemDrogaria) {
        this.imagemDrogaria = imagemDrogaria;
    }

    public Timestamp getDataExclusaoDrogaria() {
        return dataExclusaoDrogaria;
    }

    public void setDataExclusaoDrogaria(Timestamp dataExclusaoDrogaria) {
        this.dataExclusaoDrogaria = dataExclusaoDrogaria;
    }

    public String getUsuarioExclusaoDrogaria() {
        return usuarioExclusaoDrogaria;
    }

    public void setUsuarioExclusaoDrogaria(String usuarioExclusaoDrogaria) {
        this.usuarioExclusaoDrogaria = usuarioExclusaoDrogaria;
    }

    public String getJustificativaExclusaoDrogaria() {
        return justificativaExclusaoDrogaria;
    }

    public void setJustificativaExclusaoDrogaria(String justificativaExclusaoDrogaria) {
        this.justificativaExclusaoDrogaria = justificativaExclusaoDrogaria;
    }

    @Override
    public String toString() {
        return nomeDrogaria;
    }
}
