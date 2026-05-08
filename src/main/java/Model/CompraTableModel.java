package Model;

import DAO.CompraDAO;
import Objeto.Compra;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class CompraTableModel extends AbstractTableModel {

    private final List<Compra> dados = new ArrayList<>();
    private String[] colunas = {"ID Compra", "Fornecedor", "Data Compra", "Total", "Forma Pagamento", "Status"};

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
                return dados.get(linha).getCodigoNotaCompra();
            case 1:
                return dados.get(linha).getCodigoFornecedor();
            case 2:
                return dados.get(linha).getDataCompra();
            case 3:
                return dados.get(linha).getTotalCompra();
            case 4:
                return dados.get(linha).getFormaPagamento();
            case 5:
                return dados.get(linha).getStatusCompra();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 0:
                dados.get(linha).setCodigoNotaCompra((int) valor);
                break;
            case 1:
                dados.get(linha).setCodigoFornecedor((int) valor);
                break;
            case 2:
                dados.get(linha).setDataCompra((java.sql.Date) valor);
                break;
            case 3:
                dados.get(linha).setTotalCompra((double) valor);
                break;
            case 4:
                dados.get(linha).setFormaPagamento((String) valor);
                break;
            case 5:
                dados.get(linha).setStatusCompra((String) valor);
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
        List<Compra> lista = dao.read();
        if (lista != null) {
            for (Compra c : lista) {
                this.addLinha(c);
            }
        }
        this.fireTableDataChanged();
    }

    public void recarregaTabela() {
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();
    }
}
