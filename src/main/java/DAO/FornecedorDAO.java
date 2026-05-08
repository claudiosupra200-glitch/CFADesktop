package DAO;

import BD.Conexao;
import Objeto.Fornecedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class FornecedorDAO {

    public List<Fornecedor> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Fornecedor> fornecedores = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM Fornecedor");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
                f.setNomeFornecedor(rs.getString("nomeFornecedor"));
                f.setIeFornecedor(rs.getString("ieFornecedor"));
                f.setEstadoFornecedor(rs.getString("estadoFornecedor"));
                f.setCidadeFornecedor(rs.getString("cidadeFornecedor"));
                f.setCepFornecedor(rs.getString("cepFornecedor"));
                f.setNumeroFornecedor(rs.getString("numeroFornecedor"));
                f.setComplementoFornecedor(rs.getString("complementoFornecedor"));
                f.setRuaFornecedor(rs.getString("ruaFornecedor"));
                f.setBairroFornecedor(rs.getString("bairroFornecedor"));
                f.setCnpjFornecedor(rs.getString("cnpjFornecedor"));
                f.setDataCadastroFornecedor(rs.getDate("dataCadastroFornecedor"));
                f.setStatusFornecedor(rs.getString("statusFornecedor"));
                f.setImagemFornecedor(rs.getString("imagemFornecedor"));
                f.setDataExclusaoFornecedor(rs.getTimestamp("dataExclusaoFornecedor"));
                f.setUsuarioExclusaoFornecedor(rs.getString("usuarioExclusaoFornecedor"));
                f.setJustificativaExclusaoFornecedor(rs.getString("justificativaExclusaoFornecedor"));
                fornecedores.add(f);
            }
            return fornecedores;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return null;
    }

    public void create(Fornecedor f) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO Fornecedor (nomeFornecedor, ieFornecedor, estadoFornecedor, cidadeFornecedor, cepFornecedor, numeroFornecedor, complementoFornecedor, ruaFornecedor, bairroFornecedor, cnpjFornecedor, imagemFornecedor) VALUES (?,?,?,?,?,?,?,?,?,?,?)");
            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getIeFornecedor());
            stmt.setString(3, f.getEstadoFornecedor());
            stmt.setString(4, f.getCidadeFornecedor());
            stmt.setString(5, f.getCepFornecedor());
            stmt.setString(6, f.getNumeroFornecedor());
            stmt.setString(7, f.getComplementoFornecedor());
            stmt.setString(8, f.getRuaFornecedor());
            stmt.setString(9, f.getBairroFornecedor());
            stmt.setString(10, f.getCnpjFornecedor());
            stmt.setString(11, f.getImagemFornecedor());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Fornecedor cadastrado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void update(Fornecedor f) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Fornecedor SET nomeFornecedor = ?, ieFornecedor = ?, estadoFornecedor = ?, cidadeFornecedor = ?, cepFornecedor = ?, numeroFornecedor = ?, complementoFornecedor = ?, ruaFornecedor = ?, bairroFornecedor = ?, cnpjFornecedor = ?, statusFornecedor = ?, imagemFornecedor = ? WHERE codigoFornecedor = ?");
            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getIeFornecedor());
            stmt.setString(3, f.getEstadoFornecedor());
            stmt.setString(4, f.getCidadeFornecedor());
            stmt.setString(5, f.getCepFornecedor());
            stmt.setString(6, f.getNumeroFornecedor());
            stmt.setString(7, f.getComplementoFornecedor());
            stmt.setString(8, f.getRuaFornecedor());
            stmt.setString(9, f.getBairroFornecedor());
            stmt.setString(10, f.getCnpjFornecedor());
            stmt.setString(11, f.getStatusFornecedor());
            stmt.setString(12, f.getImagemFornecedor());
            stmt.setInt(13, f.getCodigoFornecedor());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Fornecedor atualizado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Fornecedor f) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Fornecedor SET statusFornecedor = 'INATIVO', dataExclusaoFornecedor = CURRENT_TIMESTAMP, usuarioExclusaoFornecedor = ?, justificativaExclusaoFornecedor = ? WHERE codigoFornecedor = ?");
            stmt.setString(1, f.getUsuarioExclusaoFornecedor());
            stmt.setString(2, f.getJustificativaExclusaoFornecedor());
            stmt.setInt(3, f.getCodigoFornecedor());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Fornecedor inativado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao inativar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
