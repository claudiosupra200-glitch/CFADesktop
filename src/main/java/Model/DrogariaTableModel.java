/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import DAO.DrogariaDAO;
import Objeto.Drogaria;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author arthur.mpenteado
 */
public class DrogariaTableModel extends AbstractTableModel {
    
    private List <Drogaria> dados = new ArrayList<>();
    private String [] colunas = {"Drogaria", "cnpj", "rua", "numero", "complemento", "bairro", "cep", "cidade", "estado"};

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

    /**
     *
     * @param rowIndex
     * @param columnIndex
     * @return
     */
    @Override
    public Object getValueAt(int linha, int coluna) {
        switch (coluna) {

            case 0: 
                return dados.get(linha).getNomeDrogaria();
            
            
            case 1: 
                return dados.get(linha).getCnpj();
            
            
            case 2:
                return dados.get(linha).getRua();
            
            
            case 3:
                return dados.get(linha).getNumero();
            
            
            case 4:
                return dados.get(linha).getComplemento();
            
            case 5:
                return dados.get(linha).getBairro();
                
            case 6:
                return dados.get(linha).getCep();
                 
            case 7:
                return dados.get(linha).getCidade();
                 
            case 8:
                return dados.get(linha).getEstado();
            
            
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {

            case 1:
                dados.get(linha).setNomeDrogaria((String) valor);
            case 2:
                dados.get(linha).setCnpj((String) valor);
                break;
            case 3:
                dados.get(linha).setRua ((String) valor);
                break;
            case 4:
                dados.get(linha).setNumero(Integer.parseInt((String) valor));
                break;
            case 5:
                dados.get(linha).setComplemento((String) valor);
                break;
            case 6:
                dados.get(linha).setBairro((String) valor);
                break;
            case 7:
                dados.get(linha).setCep((String) valor);
                break;
            case 8:
                dados.get(linha).setCidade((String) valor);
                break;
            case 9:
                dados.get(linha).setEstado((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Drogaria d) {
        this.dados.add(d);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Drogaria pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        DrogariaDAO ddao = new DrogariaDAO();

        for (Drogaria d : ddao.read()) {
            this.addLinha(d);

        }
        this.fireTableDataChanged();
    }

    public void recarregaTabela() {
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();   
    }
    
}
