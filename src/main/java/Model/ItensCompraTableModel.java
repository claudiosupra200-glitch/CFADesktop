package Model;

import DAO.ItensComprasDAO;
import Objeto.ItensCompra;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ItensCompraTableModel extends AbstractTableModel {

    private final List<ItensCompra> dados = new ArrayList<>();
    private String[] colunas = {"ID Item", "ID Compra", "Medicamento", "Quantidade", "Valor Unitário", "Valor Total"};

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
                return dados.get(linha).getCodigoItemCompra();
            case 1:
                return dados.get(linha).getCodigoNotaCompra();
            case 2:
                return dados.get(linha).getCodigoMedicamento();
            case 3:
                return dados.get(linha).getQtdMedicamento();
            case 4:
                return dados.get(linha).getValorUnitMedicamento();
            case 5:
                return dados.get(linha).getValorTotMedicamento();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 0:
                dados.get(linha).setCodigoItemCompra((int) valor);
                break;
            case 1:
                dados.get(linha).setCodigoNotaCompra((int) valor);
                break;
            case 2:
                dados.get(linha).setCodigoMedicamento((int) valor);
                break;
            case 3:
                dados.get(linha).setQtdMedicamento((int) valor);
                break;
            case 4:
                dados.get(linha).setValorUnitMedicamento((double) valor);
                break;
            case 5:
                dados.get(linha).setValorTotMedicamento((double) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(ItensCompra itc) {
        this.dados.add(itc);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public ItensCompra pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    public void recarregaTabela(int codigoNotaCompra) {
        this.dados.clear();
        ItensComprasDAO dao = new ItensComprasDAO();
        List<ItensCompra> lista = dao.readByNota(codigoNotaCompra);
        if (lista != null) {
            this.dados.addAll(lista);
        }
        this.fireTableDataChanged();
    }
}
