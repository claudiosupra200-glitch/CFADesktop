package Model;

import DAO.DrogariaDAO;
import Objeto.Drogaria;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class DrogariaTableModel extends AbstractTableModel {

    public List<Drogaria> dados = new ArrayList<>();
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
        Drogaria d = dados.get(linha);
        switch (coluna) {
            case 0:
                return d.getCodigoDrogaria();
            case 1:
                return d.getNomeDrogaria();
            case 2:
                return d.getCnpjDrogaria();
            case 3:
                return d.getIeDrogaria();
            case 4:
                return String.format("%s, %s - %s, %s-%s", 
                    d.getRuaDrogaria(), d.getNumeroDrogaria(), d.getBairroDrogaria(), 
                    d.getCidadeDrogaria(), d.getEstadoDrogaria());
            case 5:
                return d.getStatusDrogaria();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        Drogaria d = dados.get(linha);
        switch (coluna) {
            case 0:
                d.setCodigoDrogaria((int) valor);
                break;
            case 1:
                d.setNomeDrogaria((String) valor);
                break;
            case 2:
                d.setCnpjDrogaria((String) valor);
                break;
            case 3:
                d.setIeDrogaria((String) valor);
                break;
            case 5:
                d.setStatusDrogaria((String) valor);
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
