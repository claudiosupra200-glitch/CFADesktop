package Model;

import DAO.MedicamentoDAO;
import Objeto.Medicamento;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class MedicamentoTableModel extends AbstractTableModel {

    public List<Medicamento> dados = new ArrayList<>();
    private String[] colunas = {"Código", "Nome", "Descrição", "Estoque", "Valor Venda", "Status"};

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
                return dados.get(linha).getCodigoMedicamento();
            case 1:
                return dados.get(linha).getNomeMedicamento();
            case 2:
                return dados.get(linha).getDescricaoMedicamento();
            case 3:
                return dados.get(linha).getQtdEstoque();
            case 4:
                return dados.get(linha).getValorVenda();
            case 5:
                return dados.get(linha).getStatusMedicamento();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 0:
                dados.get(linha).setCodigoMedicamento((int) valor);
                break;
            case 1:
                dados.get(linha).setNomeMedicamento((String) valor);
                break;
            case 2:
                dados.get(linha).setDescricaoMedicamento((String) valor);
                break;
            case 3:
                dados.get(linha).setQtdEstoque((int) valor);
                break;
            case 4:
                dados.get(linha).setValorVenda((double) valor);
                break;
            case 5:
                dados.get(linha).setStatusMedicamento((String) valor);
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
