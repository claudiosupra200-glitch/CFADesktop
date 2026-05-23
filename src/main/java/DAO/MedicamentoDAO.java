package DAO;

import BD.Conexao;
import Objeto.Medicamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class MedicamentoDAO {

    public List<Medicamento> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Medicamento> medicamentos = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM Medicamento");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Medicamento m = new Medicamento();
                m.setCodigoMedicamento(rs.getInt("codigoMedicamento"));
                m.setDescricaoMedicamento(rs.getString("descricaoMedicamento"));
                m.setNomeMedicamento(rs.getString("nomeMedicamento"));
                m.setCodigoCatalogoMedicamento(rs.getInt("codigoCatalogoMedicamento"));
                m.setDataUltimaCompra(rs.getDate("dataUltimaCompra"));
                m.setDataUltimaVenda(rs.getDate("dataUltimaVenda"));
                m.setQtdEstoque(rs.getInt("qtdEstoque"));
                m.setValorCompra(rs.getDouble("valorCompra"));
                m.setValorVenda(rs.getDouble("valorVenda"));
                m.setDataCadastroMedicamento(rs.getDate("dataCadastroMedicamento"));
                m.setStatusMedicamento(rs.getString("statusMedicamento"));
                m.setImagemMedicamento(rs.getString("imagemMedicamento"));
                m.setDataExclusaoMedicamento(rs.getTimestamp("dataExclusaoMedicamento"));
                m.setUsuarioExclusaoMedicamento(rs.getString("usuarioExclusaoMedicamento"));
                m.setJustificativaExclusaoMedicamento(rs.getString("justificativaExclusaoMedicamento"));
                medicamentos.add(m);
            }
            return medicamentos;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return null;
    }

    public void create(Medicamento m) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO Medicamento (descricaoMedicamento, nomeMedicamento, codigoCatalogoMedicamento, qtdEstoque, valorCompra, valorVenda, imagemMedicamento) VALUES (?,?,?,?,?,?,?)");
            stmt.setString(1, m.getDescricaoMedicamento());
            stmt.setString(2, m.getNomeMedicamento());
            stmt.setInt(3, m.getCodigoCatalogoMedicamento());
            stmt.setInt(4, m.getQtdEstoque());
            stmt.setDouble(5, m.getValorCompra());
            stmt.setDouble(6, m.getValorVenda());
            stmt.setString(7, m.getImagemMedicamento());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Medicamento cadastrado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void update(Medicamento m) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Medicamento SET descricaoMedicamento = ?, nomeMedicamento = ?, codigoCatalogoMedicamento = ?, qtdEstoque = ?, valorCompra = ?, valorVenda = ?, statusMedicamento = ?, imagemMedicamento = ? WHERE codigoMedicamento = ?");
            stmt.setString(1, m.getDescricaoMedicamento());
            stmt.setString(2, m.getNomeMedicamento());
            stmt.setInt(3, m.getCodigoCatalogoMedicamento());
            stmt.setInt(4, m.getQtdEstoque());
            stmt.setDouble(5, m.getValorCompra());
            stmt.setDouble(6, m.getValorVenda());
            stmt.setString(7, m.getStatusMedicamento());
            stmt.setString(8, m.getImagemMedicamento());
            stmt.setInt(9, m.getCodigoMedicamento());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Medicamento atualizado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Medicamento m) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Medicamento SET statusMedicamento = 'INATIVO', dataExclusaoMedicamento = CURRENT_TIMESTAMP, usuarioExclusaoMedicamento = ?, justificativaExclusaoMedicamento = ? WHERE codigoMedicamento = ?");
            stmt.setString(1, m.getUsuarioExclusaoMedicamento());
            stmt.setString(2, m.getJustificativaExclusaoMedicamento());
            stmt.setInt(3, m.getCodigoMedicamento());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Medicamento inativado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao inativar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
