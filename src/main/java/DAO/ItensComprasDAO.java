package DAO;

import BD.Conexao;
import Objeto.ItensCompra;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ItensComprasDAO {

    public List<ItensCompra> readByNota(int codigoNotaCompra) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<ItensCompra> itens = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT ic.*, m.nomeMedicamento FROM ItemCompra ic LEFT JOIN Medicamento m ON ic.codigoMedicamento = m.codigoMedicamento WHERE ic.codigoNotaCompra = ?");
            stmt.setInt(1, codigoNotaCompra);
            rs = stmt.executeQuery();

            while (rs.next()) {
                ItensCompra ic = new ItensCompra();
                ic.setCodigoItemCompra(rs.getInt("codigoItemCompra"));
                ic.setCodigoNotaCompra(rs.getInt("codigoNotaCompra"));
                ic.setCodigoMedicamento(rs.getInt("codigoMedicamento"));
                ic.setQtdMedicamento(rs.getInt("qtdMedicamento"));
                ic.setValorUnitMedicamento(rs.getDouble("valorUnitMedicamento"));
                ic.setValorTotMedicamento(rs.getDouble("valorTotMedicamento"));
                ic.setNomeMedicamento(rs.getString("nomeMedicamento"));
                itens.add(ic);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter itens da compra: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return itens;
    }

    public void create(ItensCompra ic) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO ItemCompra (codigoNotaCompra, codigoMedicamento, qtdMedicamento, valorUnitMedicamento) VALUES (?,?,?,?)");
            stmt.setInt(1, ic.getCodigoNotaCompra());
            stmt.setInt(2, ic.getCodigoMedicamento());
            stmt.setInt(3, ic.getQtdMedicamento());
            stmt.setDouble(4, ic.getValorUnitMedicamento());

            stmt.execute();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar item de compra: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(int idItemCompra) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("DELETE FROM ItemCompra WHERE codigoItemCompra = ?");
            stmt.setInt(1, idItemCompra);
            stmt.execute();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover item de compra: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
