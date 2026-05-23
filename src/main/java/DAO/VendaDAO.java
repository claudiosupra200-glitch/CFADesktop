package DAO;

import BD.Conexao;
import Objeto.Venda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class VendaDAO {

    public List<Venda> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Venda> vendas = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT nv.*, d.nomeDrogaria FROM NotaVenda nv LEFT JOIN Drogaria d ON nv.codigoDrogaria = d.codigoDrogaria");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Venda v = new Venda();
                v.setCodigoNotaVenda(rs.getInt("codigoNotaVenda"));
                v.setDataVenda(rs.getDate("dataVenda"));
                v.setTotalVenda(rs.getDouble("totalVenda"));
                v.setStatusVenda(rs.getString("statusVenda"));
                v.setCodigoDrogaria(rs.getInt("codigoDrogaria"));
                v.setNomeDrogaria(rs.getString("nomeDrogaria"));
                v.setFormaPagamento(rs.getString("formaPagamento"));
                v.setDataExclusaoNotaVenda(rs.getTimestamp("dataExclusaoNotaVenda"));
                v.setUsuarioExclusaoNotaVenda(rs.getString("usuarioExclusaoNotaVenda"));
                v.setJustificativaExclusaoNotaVenda(rs.getString("justificativaExclusaoNotaVenda"));
                vendas.add(v);
            }
            return vendas;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return null;
    }

    public int create(Venda v) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int id = -1;

        try {
            stmt = con.prepareStatement("INSERT INTO NotaVenda (codigoDrogaria, formaPagamento) VALUES (?,?)", PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, v.getCodigoDrogaria());
            stmt.setString(2, v.getFormaPagamento());

            stmt.execute();
            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar venda: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return id;
    }

    public void updateStatus(int id, String status) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE NotaVenda SET statusVenda = ? WHERE codigoNotaVenda = ?");
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar status da venda: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Venda v) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE NotaVenda SET statusVenda = 'EXCLUIDA', dataExclusaoNotaVenda = CURRENT_TIMESTAMP, usuarioExclusaoNotaVenda = ?, justificativaExclusaoNotaVenda = ? WHERE codigoNotaVenda = ?");
            stmt.setString(1, v.getUsuarioExclusaoNotaVenda());
            stmt.setString(2, v.getJustificativaExclusaoNotaVenda());
            stmt.setInt(3, v.getCodigoNotaVenda());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Venda excluída com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
