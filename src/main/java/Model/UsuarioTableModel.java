package Model;

import DAO.UsuarioDAO;
import Objeto.Usuario;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class UsuarioTableModel extends AbstractTableModel {

    public List<Usuario> dados = new ArrayList<>();
    private String[] colunas = {"Código", "Nome", "Login", "Email", "Tipo", "Status"};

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
                return dados.get(linha).getCodigoUsuario();
            case 1:
                return dados.get(linha).getNomeUsuario();
            case 2:
                return dados.get(linha).getLoginUsuario();
            case 3:
                return dados.get(linha).getEmailUsuario();
            case 4:
                return dados.get(linha).getTipoUsuario();
            case 5:
                return dados.get(linha).getStatusUsuario();
        }
        return null;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        switch (coluna) {
            case 0:
                dados.get(linha).setCodigoUsuario((int) valor);
                break;
            case 1:
                dados.get(linha).setNomeUsuario((String) valor);
                break;
            case 2:
                dados.get(linha).setLoginUsuario((String) valor);
                break;
            case 3:
                dados.get(linha).setEmailUsuario((String) valor);
                break;
            case 4:
                dados.get(linha).setTipoUsuario((String) valor);
                break;
            case 5:
                dados.get(linha).setStatusUsuario((String) valor);
                break;
        }
        this.fireTableRowsUpdated(linha, linha);
    }

    public void addLinha(Usuario u) {
        this.dados.add(u);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Usuario pegaDadosLinha(int linha) {
        return dados.get(linha);
    }

    private void lerDados() {
        UsuarioDAO dao = new UsuarioDAO();
        List<Usuario> lista = dao.read();
        if (lista != null) {
            for (Usuario u : lista) {
                this.addLinha(u);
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
