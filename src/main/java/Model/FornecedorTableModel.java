/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import DAO.FornecedorDAO;
import Objeto.Fornecedor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author claudio.ncjunior
 */
public class FornecedorTableModel extends AbstractTableModel {

    private List<Fornecedor> dados = new ArrayList<>();
    private String[] colunas = {"ID, Fornecedor", "CNPJ", "InsciçãoEstadual", "Rua", "Numero", "Complemento", "Bairro", "CEP", "Cidade", "Estado"};

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public int getRowCount() {
        return dados.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        switch (coluna) {
            case 0:
                return dados.get(linha).getIdFornecedor();
            case 1:
                return dados.get(linha).getNomeFornecedor();
            case 2:
                return dados.get(linha).getCnpj();
            case 3:
                return dados.get(linha).getInscricaoEstadual();
            case 4:
                return dados.get(linha).getRua();
            case 5:
                return dados.get(linha).getNumero();
            case 6:
                return dados.get(linha).getComplemento();
            case 7:
                return dados.get(linha).getBairro();
            case 8:
                return dados.get(linha).getCep();
            case 9:
                return dados.get(linha).getCidade();
            case 10:
                return dados.get(linha).getEstado();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {

             case 0:
                dados.get(linha).setIdFornecedor((int) valor);
                break;
            case 1:
                dados.get(linha).setNomeFornecedor((String) valor);
                break;
            case 2:
                dados.get(linha).setCnpj((String) valor);
                break;
            case 3:
                dados.get(linha).setInscricaoEstadual(Integer.parseInt((String) valor));
                break;
            case 4:
                dados.get(linha).setRua((String) valor);
                break;
            case 5:
                dados.get(linha).setNumero(Integer.parseInt((String) valor));
                break;
            case 6:
                dados.get(linha).setComplemento((String) valor);
                break;
            case 7:
                dados.get(linha).setBairro((String) valor);
                break;
            case 8:
                dados.get(linha).setCep((String) valor);
                break;
            case 9:
                dados.get(linha).setCidade((String) valor);
                break;
            case 10:
                dados.get(linha).setEstado((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Fornecedor f) {
        this.dados.add(f);
        System.out.println(dados.size());
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Fornecedor pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        FornecedorDAO dao = new FornecedorDAO();
     
        for (Fornecedor f : dao.read()) {
            this.addLinha(f);
        }
        
        this.fireTableDataChanged();
    }

    public void recarregaTabela() {
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();
    }

}
