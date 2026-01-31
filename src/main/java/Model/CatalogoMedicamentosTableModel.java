/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import DAO.CatalogoMedicamentosDAO;
import Objeto.Fornecedor;
import DAO.FornecedorDAO;
import Objeto.CatalogoMedicamentos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author claudio.ncjunior
 */
public class CatalogoMedicamentosTableModel extends AbstractTableModel {
    
    
    FornecedorDAO dao = new FornecedorDAO();
    
      public final List<CatalogoMedicamentos> dados = new ArrayList<>();
    private String[] colunas = {"Descrição", "Valor", "Fornecedor"};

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
            case 2:
                Fornecedor f = dao.buscarPorId(dados.get(linha).getIdfornecedor());
            return f != null ? f.getNomeFornecedor(): "Sem fornecedor";
            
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
    
    
    public void addLinha(CatalogoMedicamentos cm) {
        this.dados.add(cm);
        this.fireTableDataChanged();
    }
    
    public CatalogoMedicamentos pegaDadosLinha(int linha) {
        return dados.get(linha);
    }
    
    public void recarregaTabela() {
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();
    }

    private void lerDados() {
        CatalogoMedicamentosDAO dao = new CatalogoMedicamentosDAO();

        for (CatalogoMedicamentos cm : dao.read()) {
            this.addLinha(cm);

        }
        this.fireTableDataChanged();
    }
}
