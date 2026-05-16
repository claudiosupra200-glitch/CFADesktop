package Model;

import DAO.VendaDAO;
import Objeto.Venda;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class VendaTableModel extends AbstractTableModel {

    private final List<Venda> dados = new ArrayList<>();
    private String[] colunas = {"Código Nota de Venda", "Data de Venda", "Valor Total", "Status", "Nome Drogaria"};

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
                return dados.get(linha).getCodigoNotaVenda();
            case 1:
                return dados.get(linha).getDataVenda();
            case 2:
                return dados.get(linha).getTotalVenda();
            case 3:
                return dados.get(linha).getStatusVenda();
            case 4:
                return dados.get(linha).getNomeDrogaria();
        }
        return null;
    }

    public void addLinha(Venda v) {
        this.dados.add(v);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Venda pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        VendaDAO dao = new VendaDAO();
        List<Venda> lista = dao.read();
        if (lista != null) {
            for (Venda v : lista) {
                this.addLinha(v);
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
