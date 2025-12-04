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
public class ItensCompraTableModel extends AbstractTableModel  {
    

    private final List<ItensCompra> dados = new ArrayList<>();
    private String[] colunas = {"Nota Fiscal", "Data Compra", "Data Entrega", "Total Nota", "Forma Pagamento"};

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
                return dados.get(linha).getNumeroNotaFiscal();
            case 1:
                return dados.get(linha).getDataCompra();
            case 2:
                return dados.get(linha).getDataEntrega();
            case 3:
                return dados.get(linha).getTotalNota();
            case 4:
                return dados.get(linha).getFormaPagamento();

        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 1:
                dados.get(linha).setNumeroNotaFiscal(Integer.parseInt((String) valor));
                break;
            case 2:
                dados.get(linha).setDataCompra((String) valor);
                break;
            case 3:
                dados.get(linha).setDataEntrega((String) valor);
                break;
            case 4:
                dados.get(linha).setTotalNota((String) valor);
                break;
            case 5:
                dados.get(linha).setFormaPagamento((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Compra c) {
        this.dados.add(c);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Compra pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        CompraDAO dao = new CompraDAO();

        for (Compra c : dao.read()) {
            this.addLinha(c);

        }
        this.fireTableDataChanged();
    }

    public void recarregaTabela() {
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();
    }
}
}
