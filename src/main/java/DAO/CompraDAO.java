package DAO;

import BD.Conexao;
import Objeto.Compra;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CompraDAO {

    public List<Compra> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Compra> compras = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT nc.*, f.nomeFornecedor FROM NotaCompra nc LEFT JOIN Fornecedor f ON nc.codigoFornecedor = f.codigoFornecedor");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Compra c = new Compra();
                c.setCodigoNotaCompra(rs.getInt("codigoNotaCompra"));
                c.setDataCompra(rs.getDate("dataCompra"));
                c.setTotalCompra(rs.getDouble("totalCompra"));
                c.setStatusCompra(rs.getString("statusCompra"));
                c.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
                c.setNomeFornecedor(rs.getString("nomeFornecedor"));
                c.setFormaPagamento(rs.getString("formaPagamento"));
                c.setDataExclusaoNotaCompra(rs.getTimestamp("dataExclusaoNotaCompra"));
                c.setUsuarioExclusaoNotaCompra(rs.getString("usuarioExclusaoNotaCompra"));
                c.setJustificativaExclusaoNotaCompra(rs.getString("justificativaExclusaoNotaCompra"));
                compras.add(c);
            }
            return compras;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return null;
    }

    public int create(Compra c) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int id = -1;

        try {
            stmt = con.prepareStatement("INSERT INTO NotaCompra (codigoFornecedor, formaPagamento) VALUES (?,?)", PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, c.getCodigoFornecedor());
            stmt.setString(2, c.getFormaPagamento());

            stmt.execute();
            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar compra: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return id;
    }

    public void updateStatus(int id, String status) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE NotaCompra SET statusCompra = ? WHERE codigoNotaCompra = ?");
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar status da compra: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Compra c) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE NotaCompra SET statusCompra = 'EXCLUIDA', dataExclusaoNotaCompra = CURRENT_TIMESTAMP, usuarioExclusaoNotaCompra = ?, justificativaExclusaoNotaCompra = ? WHERE codigoNotaCompra = ?");
            stmt.setString(1, c.getUsuarioExclusaoNotaCompra());
            stmt.setString(2, c.getJustificativaExclusaoNotaCompra());
            stmt.setInt(3, c.getCodigoNotaCompra());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Compra excluída com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
