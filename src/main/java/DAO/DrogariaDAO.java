package DAO;

import BD.Conexao;
import Objeto.Drogaria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DrogariaDAO {

    public List<Drogaria> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Drogaria> drogarias = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM Drogaria");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Drogaria d = new Drogaria();
                d.setCodigoDrogaria(rs.getInt("codigoDrogaria"));
                d.setNomeDrogaria(rs.getString("nomeDrogaria"));
                d.setIeDrogaria(rs.getString("ieDrogaria"));
                d.setEstadoDrogaria(rs.getString("estadoDrogaria"));
                d.setCidadeDrogaria(rs.getString("cidadeDrogaria"));
                d.setCepDrogaria(rs.getString("cepDrogaria"));
                d.setNumeroDrogaria(rs.getString("numeroDrogaria"));
                d.setComplementoDrogaria(rs.getString("complementoDrogaria"));
                d.setRuaDrogaria(rs.getString("ruaDrogaria"));
                d.setBairroDrogaria(rs.getString("bairroDrogaria"));
                d.setCnpjDrogaria(rs.getString("cnpjDrogaria"));
                d.setDataCadastroDrogaria(rs.getDate("dataCadastroDrogaria"));
                d.setStatusDrogaria(rs.getString("statusDrogaria"));
                d.setImagemDrogaria(rs.getString("imagemDrogaria"));
                d.setDataExclusaoDrogaria(rs.getTimestamp("dataExclusaoDrogaria"));
                d.setUsuarioExclusaoDrogaria(rs.getString("usuarioExclusaoDrogaria"));
                d.setJustificativaExclusaoDrogaria(rs.getString("justificativaExclusaoDrogaria"));
                drogarias.add(d);
            }
            return drogarias;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return null;
    }

    public void create(Drogaria d) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO Drogaria (nomeDrogaria, ieDrogaria, estadoDrogaria, cidadeDrogaria, cepDrogaria, numeroDrogaria, complementoDrogaria, ruaDrogaria, bairroDrogaria, cnpjDrogaria,statusDrogaria, imagemDrogaria) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)");
            stmt.setString(1, d.getNomeDrogaria());
            stmt.setString(2, d.getIeDrogaria());
            stmt.setString(3, d.getEstadoDrogaria());
            stmt.setString(4, d.getCidadeDrogaria());
            stmt.setString(5, d.getCepDrogaria());
            stmt.setString(6, d.getNumeroDrogaria());
            stmt.setString(7, d.getComplementoDrogaria());
            stmt.setString(8, d.getRuaDrogaria());
            stmt.setString(9, d.getBairroDrogaria());
            stmt.setString(10, d.getCnpjDrogaria());
            stmt.setString(11, d.getStatusDrogaria());
            stmt.setString(12, d.getImagemDrogaria());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Drogaria cadastrada com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void update(Drogaria d) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Drogaria SET nomeDrogaria = ?, ieDrogaria = ?, estadoDrogaria = ?, cidadeDrogaria = ?, cepDrogaria = ?, numeroDrogaria = ?, complementoDrogaria = ?, ruaDrogaria = ?, bairroDrogaria = ?, cnpjDrogaria = ?, statusDrogaria = ?, imagemDrogaria = ? WHERE codigoDrogaria = ?");
            stmt.setString(1, d.getNomeDrogaria());
            stmt.setString(2, d.getIeDrogaria());
            stmt.setString(3, d.getEstadoDrogaria());
            stmt.setString(4, d.getCidadeDrogaria());
            stmt.setString(5, d.getCepDrogaria());
            stmt.setString(6, d.getNumeroDrogaria());
            stmt.setString(7, d.getComplementoDrogaria());
            stmt.setString(8, d.getRuaDrogaria());
            stmt.setString(9, d.getBairroDrogaria());
            stmt.setString(10, d.getCnpjDrogaria());
            stmt.setString(11, d.getStatusDrogaria());
            stmt.setString(12, d.getImagemDrogaria());
            stmt.setInt(13, d.getCodigoDrogaria());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Drogaria atualizada com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Drogaria d) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Drogaria SET statusDrogaria = 'INATIVO', dataExclusaoDrogaria = CURRENT_TIMESTAMP, usuarioExclusaoDrogaria = ?, justificativaExclusaoDrogaria = ? WHERE codigoDrogaria = ?");
            stmt.setString(1, d.getUsuarioExclusaoDrogaria());
            stmt.setString(2, d.getJustificativaExclusaoDrogaria());
            stmt.setInt(3, d.getCodigoDrogaria());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Drogaria inativada com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao inativar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
