package Model;

import DAO.DrogariaDAO;
import Objeto.Drogaria;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class DrogariaTableModel extends AbstractTableModel {

    public List<Drogaria> dados = new ArrayList<>();
    private String[] colunas = {"Código", "Drogaria", "CNPJ", "Inscrição Estadual", "Rua", "Numero", "Complemento", "Bairro", "CEP", "Cidade", "Estado", "Status"};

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
                return dados.get(linha).getCodigoDrogaria();
            case 1:
                return dados.get(linha).getNomeDrogaria();
            case 2:
                return dados.get(linha).getCnpjDrogaria();
            case 3:
                return dados.get(linha).getIeDrogaria();
            case 4:
                return dados.get(linha).getRuaDrogaria();
            case 5:
                return dados.get(linha).getNumeroDrogaria();
            case 6:
                return dados.get(linha).getComplementoDrogaria();
            case 7:
                return dados.get(linha).getBairroDrogaria();
            case 8:
                return dados.get(linha).getCepDrogaria();
            case 9:
                return dados.get(linha).getCidadeDrogaria();
            case 10:
                return dados.get(linha).getEstadoDrogaria();
            case 11:
                return dados.get(linha).getStatusDrogaria();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 0:
                dados.get(linha).setCodigoDrogaria((int) valor);
                break;
            case 1:
                dados.get(linha).setNomeDrogaria((String) valor);
                break;
            case 2:
                dados.get(linha).setCnpjDrogaria((String) valor);
                break;
            case 3:
                dados.get(linha).setIeDrogaria((String) valor);
                break;
            case 4:
                dados.get(linha).setRuaDrogaria((String) valor);
                break;
            case 5:
                dados.get(linha).setNumeroDrogaria((String) valor);
                break;
            case 6:
                dados.get(linha).setComplementoDrogaria((String) valor);
                break;
            case 7:
                dados.get(linha).setBairroDrogaria((String) valor);
                break;
            case 8:
                dados.get(linha).setCepDrogaria((String) valor);
                break;
            case 9:
                dados.get(linha).setCidadeDrogaria((String) valor);
                break;
            case 10:
                dados.get(linha).setEstadoDrogaria((String) valor);
                break;
            case 11:
                dados.get(linha).setStatusDrogaria((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Drogaria d) {
        this.dados.add(d);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Drogaria pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        DrogariaDAO dao = new DrogariaDAO();
        List<Drogaria> lista = dao.read();
        if (lista != null) {
            for (Drogaria d : lista) {
                this.addLinha(d);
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
