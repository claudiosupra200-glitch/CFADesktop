package DAO;

import BD.Conexao;
import Objeto.ItensVenda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ItensVendaDAO {

    public List<ItensVenda> readByNota(int codigoNotaVenda) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<ItensVenda> itens = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT iv.*, m.nomeMedicamento FROM ItemVenda iv LEFT JOIN Medicamento m ON iv.codigoMedicamento = m.codigoMedicamento WHERE iv.codigoNotaVenda = ?");
            stmt.setInt(1, codigoNotaVenda);
            rs = stmt.executeQuery();

            while (rs.next()) {
                ItensVenda iv = new ItensVenda();
                iv.setCodigoItemVenda(rs.getInt("codigoItemVenda"));
                iv.setCodigoNotaVenda(rs.getInt("codigoNotaVenda"));
                iv.setCodigoMedicamento(rs.getInt("codigoMedicamento"));
                iv.setQtdMedicamento(rs.getInt("qtdMedicamento"));
                iv.setValorUnitMedicamento(rs.getDouble("valorUnitMedicamento"));
                iv.setValorTotMedicamento(rs.getDouble("valorTotMedicamento"));
                iv.setNomeMedicamento(rs.getString("nomeMedicamento"));
                itens.add(iv);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter itens da venda: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return itens;
    }

    public void create(ItensVenda iv) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO ItemVenda (codigoNotaVenda, codigoMedicamento, qtdMedicamento, valorUnitMedicamento) VALUES (?,?,?,?)");
            stmt.setInt(1, iv.getCodigoNotaVenda());
            stmt.setInt(2, iv.getCodigoMedicamento());
            stmt.setInt(3, iv.getQtdMedicamento());
            stmt.setDouble(4, iv.getValorUnitMedicamento());

            stmt.execute();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar item de venda: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(int idItemVenda) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("DELETE FROM ItemVenda WHERE codigoItemVenda = ?");
            stmt.setInt(1, idItemVenda);
            stmt.execute();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover item de venda: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
