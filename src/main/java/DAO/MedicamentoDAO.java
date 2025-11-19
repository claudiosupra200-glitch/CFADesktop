/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

/**
 *
 * @author claudio.ncjunior
 */
public class MedicamentoDAO {

    public List<Medicamento> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Medicamento> medicamentos = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM tbl_medicamento");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Medicamento m = new Medicamento();
                m.setIdMedicamento(rs.getInt("idMedicamento"));
                m.setDescricao(rs.getString("descricao"));
                m.setDataUltimaCompra(rs.getString("dataUltimaCompra"));
                m.setQuantidadeEstoque(rs.getInt("quantidadeEstoque"));
                m.setValorCusto(rs.getDouble("valorCusto"));
                m.setValorVenda(rs.getDouble("valorVenda"));
                m.setFornecedor(rs.getInt("idFornecedor"));
                medicamentos.add(m);
            }
        } catch (SQLException e) {
            JOptionPane.showConfirmDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return medicamentos;
    }

    public void create(Medicamento m) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO tbl_medicamento (descricao, dataUltimaCompra, quantidadeEstoque, valorCusto, valorVenda, idFornecedor) VALUES (?,?,?,?,?,?)");
            stmt.setString(1, m.getDescricao());
            stmt.setString(2, m.getDataUltimaCompra());
            stmt.setInt(3, m.getQuantidadeEstoque());
            stmt.setDouble(4, m.getValorCusto());
            stmt.setDouble(5, m.getValorVenda());
            stmt.setInt(6, m.getFornecedor());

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
            stmt = con.prepareStatement("UPDATE tbl_medicamento set descricao = ?, dataUltimaCompra = ?, quantidadeEstoque = ?, valorCusto = ?, valorVenda = ? where idMedicamento = ?");
            stmt.setString(1, m.getDescricao());
            stmt.setString(2, m.getDataUltimaCompra());
            stmt.setInt(3, m.getQuantidadeEstoque());
            stmt.setDouble(4, m.getValorCusto());
            stmt.setDouble(5, m.getValorVenda());
            stmt.setInt(6, m.getIdMedicamento());

            stmt.execute();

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
            stmt = con.prepareStatement("DELETE FROM tbl_medicamento where idMedicamento = ?");
            stmt.setInt(1, m.getIdMedicamento());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Medicamento removido com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

}
