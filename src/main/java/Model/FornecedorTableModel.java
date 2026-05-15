package Model;

import DAO.FornecedorDAO;
import Objeto.Fornecedor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class FornecedorTableModel extends AbstractTableModel {

    public List<Fornecedor> dados = new ArrayList<>();
    private String[] colunas = {"Código", "Nome", "CNPJ", "IE", "Localização (Endereço)", "Status"};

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
        Fornecedor f = dados.get(linha);
        switch (coluna) {
            case 0:
                return f.getCodigoFornecedor();
            case 1:
                return f.getNomeFornecedor();
            case 2:
                return f.getCnpjFornecedor();
            case 3:
                return f.getIeFornecedor();
            case 4:
                return String.format("%s, %s - %s, %s-%s", 
                    f.getRuaFornecedor(), f.getNumeroFornecedor(), f.getBairroFornecedor(), 
                    f.getCidadeFornecedor(), f.getEstadoFornecedor());
            case 5:
                return f.getStatusFornecedor();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        Fornecedor f = dados.get(linha);
        switch (coluna) {
            case 0:
                f.setCodigoFornecedor((int) valor);
                break;
            case 1:
                f.setNomeFornecedor((String) valor);
                break;
            case 2:
                f.setCnpjFornecedor((String) valor);
                break;
            case 3:
                f.setIeFornecedor((String) valor);
                break;
            case 5:
                f.setStatusFornecedor((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Fornecedor f) {
        this.dados.add(f);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Fornecedor pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        FornecedorDAO dao = new FornecedorDAO();
        List<Fornecedor> lista = dao.read();
        if (lista != null) {
            for (Fornecedor f : lista) {
                this.addLinha(f);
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
