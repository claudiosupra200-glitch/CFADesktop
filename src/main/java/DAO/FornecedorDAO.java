/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

/**
 *
 * @author claudio.ncjunior
 */

public class FornecedorDAO {

    public List<Fornecedor> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Fornecedor> fornecedores = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM tbl_fornecedor");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("idfornecedor"));
                f.setNomeFornecedor(rs.getString("nomefornecedor"));
                f.setCnpj(rs.getString("cnpj"));
                f.setInscricaoEstadual(rs.getInt("inscricaoestadual"));
                f.setRua(rs.getString("rua"));
                f.setNumero(rs.getInt("numero"));
                f.setComplemento(rs.getString("complemento"));
                f.setBairro(rs.getString("bairro"));
                f.setCep(rs.getString("cep"));
                f.setCidade(rs.getString("cidade"));
                f.setEstado(rs.getString("estado"));   
                fornecedores.add(f);
            }
            
            return fornecedores;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados" + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
           
       return null;
        
    }

    public void create(Fornecedor f) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO tbl_fornecedor (nomefornecedor, cnpj, inscricaoestadual, rua, numero, complemento, bairro, cep, cidade, estado) VALUES (?,?,?,?,?,?,?,?,?,?)");
            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getCnpj());
            stmt.setInt(3, f.getInscricaoEstadual());
            stmt.setString(4, f.getRua());
            stmt.setInt(5, f.getNumero());
            stmt.setString(6, f.getComplemento());
            stmt.setString(7, f.getBairro());
            stmt.setString(8, f.getCep());
            stmt.setString(9, f.getCidade());
            stmt.setString(10, f.getEstado());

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
            stmt = con.prepareStatement("UPDATE tbl_fornecedor SET nomefornecedor = ?, cnpj = ?, inscricaoestadual = ?, rua = ?, numero = ?, complemento = ?, bairro = ?, cep = ?, cidade = ?, estado = ? WHERE idfornecedor = ?");
            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getCnpj());
            stmt.setInt(3, f.getInscricaoEstadual());
            stmt.setString(4, f.getRua());
            stmt.setInt(5, f.getNumero());
            stmt.setString(6, f.getComplemento());
            stmt.setString(7, f.getBairro());
            stmt.setString(8, f.getCep());
            stmt.setString(9, f.getCidade());
            stmt.setString(10, f.getEstado());
            stmt.setInt(11, f.getIdFornecedor());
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
            stmt = con.prepareStatement("DELETE FROM tbl_fornecedor where idfornecedor = ?");
            stmt.setInt(1, f.getIdFornecedor());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Fornecedor removido com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public List<Fornecedor> listarTodos() {
        
         List<Fornecedor> lista = new ArrayList<>();
    String sql = "SELECT * FROM fornecedor";

    try (Connection conn = Conexao.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Fornecedor f = new Fornecedor();
            f.setIdFornecedor(rs.getInt("id"));
            f.setNomeFornecedor(rs.getString("nome"));
            f.setCnpj(rs.getString("cnpj"));
            f.setInscricaoEstadual(rs.getInt("inscricao_estadual"));
            f.setRua(rs.getString("rua"));
            f.setNumero(rs.getInt("numero"));
            f.setComplemento(rs.getString("complemento"));
            f.setBairro(rs.getString("bairro"));
            f.setCep(rs.getString("cep"));
            f.setCidade(rs.getString("cidade"));
            f.setEstado(rs.getString("estado"));
            lista.add(f);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}
       
    }
