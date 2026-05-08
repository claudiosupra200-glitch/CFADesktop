package Model;

import DAO.ItensVendaDAO;
import Objeto.ItensVenda;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ItensVendaTableModel extends AbstractTableModel {

    private final List<ItensVenda> dados = new ArrayList<>();
    private String[] colunas = {"ID Item", "ID Venda", "Medicamento", "Quantidade", "Valor Unitário", "Valor Total"};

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
                return dados.get(linha).getCodigoItemVenda();
            case 1:
                return dados.get(linha).getCodigoNotaVenda();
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
                dados.get(linha).setCodigoItemVenda((int) valor);
                break;
            case 1:
                dados.get(linha).setCodigoNotaVenda((int) valor);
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

    public void addLinha(ItensVenda iv) {
        this.dados.add(iv);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public ItensVenda pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    public void recarregaTabela(int codigoNotaVenda) {
        this.dados.clear();
        ItensVendaDAO dao = new ItensVendaDAO();
        List<ItensVenda> lista = dao.readByNota(codigoNotaVenda);
        if (lista != null) {
            this.dados.addAll(lista);
        }
        this.fireTableDataChanged();
    }
}
