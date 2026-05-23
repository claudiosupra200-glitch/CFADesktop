package Model;

import DAO.MedicamentoDAO;
import Objeto.Medicamento;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class MedicamentoTableModel extends AbstractTableModel {

    public List<Medicamento> dados = new ArrayList<>();
    private String[] colunas = {"Código", "Nome", "Fornecedor", "Quantidade em estoque", "Valor de Compra", "Valor de Venda", "Status"};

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
        Medicamento m = dados.get(linha);
        switch (coluna) {
            case 0:
                return m.getCodigoMedicamento();
            case 1:
                return m.getNomeMedicamento();
            case 2:
                return m.getCodigoCatalogoMedicamento(); // Representa o Fornecedor
            case 3:
                return m.getQtdEstoque();
            case 4:
                return String.format("R$ %.2f", m.getValorCompra());
            case 5:
                return String.format("R$ %.2f", m.getValorVenda());
            case 6:
                return m.getStatusMedicamento();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        Medicamento m = dados.get(linha);
        switch (coluna) {
            case 0:
                m.setCodigoMedicamento((int) valor);
                break;
            case 1:
                m.setNomeMedicamento((String) valor);
                break;
            case 2:
                m.setCodigoCatalogoMedicamento((int) valor);
                break;
            case 3:
                m.setQtdEstoque((int) valor);
                break;
            case 4:
                m.setValorCompra((double) valor);
                break;
            case 5:
                m.setValorVenda((double) valor);
                break;
            case 6:
                m.setStatusMedicamento((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Medicamento m) {
        this.dados.add(m);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Medicamento pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        MedicamentoDAO dao = new MedicamentoDAO();
        List<Medicamento> lista = dao.read();
        if (lista != null) {
            for (Medicamento m : lista) {
                this.addLinha(m);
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
