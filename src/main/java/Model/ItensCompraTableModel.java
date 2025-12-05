/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import DAO.ItensComprasDAO;
import Objeto.ItensCompra;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


/**
 *
 * @author arthur.mpenteado
 */
public class ItensCompraTableModel extends AbstractTableModel {

    private final List<ItensCompra> dados = new ArrayList<>();
    private String[] colunas = {"quantidade", "valorUnitario", "ValorTotal"};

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
                return dados.get(linha).getQuantidade();
            case 1:
                return dados.get(linha).getValorUnitario();
            case 2:
                return dados.get(linha).getValorTotal();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 1:
                dados.get(linha).setQuantidade(Integer.parseInt((String) valor));
                break;
            case 2:
                dados.get(linha).setValorUnitario(Double.valueOf((String) valor));
                break;
            case 3:
                dados.get(linha).setValorTotal(Double.valueOf((String) valor));
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(ItensCompra ic) {
        this.dados.add(ic);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public ItensCompra pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        ItensComprasDAO dao = new ItensComprasDAO();

        for (ItensCompra ic : dao.read()) {
            this.addLinha(ic);

        }
        this.fireTableDataChanged();
    }

    public void recarregaTabela() {
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();
    }
}
