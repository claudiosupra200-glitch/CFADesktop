package Model;

import DAO.FornecedorDAO;
import Objeto.Fornecedor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class FornecedorTableModel extends AbstractTableModel {

    public List<Fornecedor> dados = new ArrayList<>();
    private String[] colunas = {"Código", "Fornecedor", "CNPJ", "Inscrição Estadual", "Rua", "Numero", "Complemento", "Bairro", "CEP", "Cidade", "Estado", "Status"};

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
                return dados.get(linha).getCodigoFornecedor();
            case 1:
                return dados.get(linha).getNomeFornecedor();
            case 2:
                return dados.get(linha).getCnpjFornecedor();
            case 3:
                return dados.get(linha).getIeFornecedor();
            case 4:
                return dados.get(linha).getRuaFornecedor();
            case 5:
                return dados.get(linha).getNumeroFornecedor();
            case 6:
                return dados.get(linha).getComplementoFornecedor();
            case 7:
                return dados.get(linha).getBairroFornecedor();
            case 8:
                return dados.get(linha).getCepFornecedor();
            case 9:
                return dados.get(linha).getCidadeFornecedor();
            case 10:
                return dados.get(linha).getEstadoFornecedor();
            case 11:
                return dados.get(linha).getStatusFornecedor();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 0:
                dados.get(linha).setCodigoFornecedor((int) valor);
                break;
            case 1:
                dados.get(linha).setNomeFornecedor((String) valor);
                break;
            case 2:
                dados.get(linha).setCnpjFornecedor((String) valor);
                break;
            case 3:
                dados.get(linha).setIeFornecedor((String) valor);
                break;
            case 4:
                dados.get(linha).setRuaFornecedor((String) valor);
                break;
            case 5:
                dados.get(linha).setNumeroFornecedor((String) valor);
                break;
            case 6:
                dados.get(linha).setComplementoFornecedor((String) valor);
                break;
            case 7:
                dados.get(linha).setBairroFornecedor((String) valor);
                break;
            case 8:
                dados.get(linha).setCepFornecedor((String) valor);
                break;
            case 9:
                dados.get(linha).setCidadeFornecedor((String) valor);
                break;
            case 10:
                dados.get(linha).setEstadoFornecedor((String) valor);
                break;
            case 11:
                dados.get(linha).setStatusFornecedor((String) valor);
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
