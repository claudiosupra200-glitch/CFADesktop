/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import DAO.CatalogoMedicamentosDAO;
import Objeto.CatalogoMedicamentos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel
/**
 *
 * @author claudio.ncjunior
 */
public class CatalogoMedicamentosTableModel {
    
      private final List<CatalogoMedicamentos> dados = new ArrayList<>();
    private String[] colunas = {"Descrição", "Valor"};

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
                return dados.get(linha).getDescricao();
            case 1:
                return dados.get(linha).getValorCusto();
            
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 1:
                dados.get(linha).setDescricao((String) valor);
                break;
            case 2:
                dados.get(linha).setValorCusto(Double.parseDouble((String) valor));
                break;
                    }
        this.fireTableRowsUpdated(linha, linha);
    }
    
    
    
    public  pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        CatalogoMedicamentosDAO dao = new CatalogoMedicamentosDAO();

        for (CatalogoMedicamentos c : dao.read()) {
            this.addLinha(c);

        }
        this.fireTableDataChanged();
}
