/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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


/**
 *
 * @author arthur.mpenteado
 */
public class DrogariaDAO {

    public List<Drogaria> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Drogaria> drogarias = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM tbl_drogaria");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Drogaria d = new Drogaria();
                d.setIdDrogaria(rs.getInt("idDrogaria"));
                d.setNomeDrogaria(rs.getString("nomeDrogaria"));
                d.setCnpj(rs.getString("cnpj"));
                d.setRua(rs.getString("rua"));
                d.setNumero(rs.getInt("numero"));
                d.setComplemento(rs.getString("complemento"));
                d.setBairro(rs.getString("bairro"));
                d.setCep(rs.getString("cep"));
                d.setCidade(rs.getString("cidade"));
                d.setEstado(rs.getString("estado"));
                
                drogarias.add(d);
            }
        } catch (SQLException e) {
            JOptionPane.showConfirmDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return drogarias;
    }

    public void create(Drogaria d) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO tbl_drogaria (nomeDrogaria, cnpj, rua, numero, complemento, bairro, cep, cidade, estado) VALUES (?,?,?,?,?,?,?,?,?)");
            stmt.setString(1, d.getNomeDrogaria());
            stmt.setString(2, d.getCnpj());
            stmt.setString(3, d.getRua());
            stmt.setInt(4, d.getNumero());
            stmt.setString(5, d.getComplemento());
            stmt.setString(6, d.getBairro());
            stmt.setString(7, d.getCep());
            stmt.setString(8, d.getCidade());
            stmt.setString(9, d.getEstado());
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Drogaria cadastrado com sucesso!");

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
            stmt = con.prepareStatement("UPDATE tbl_drogaria set nomeDrogaria = ?, cnpj = ?, rua = ?, numero = ?, complemento = ?, bairro = ?, cep = ?, cidade = ?, estado = ? where idDrogaria = ?");
            stmt.setString(1, d.getNomeDrogaria());
            stmt.setString(2, d.getCnpj());
            stmt.setString(3, d.getRua());
            stmt.setInt(4, d.getNumero());
            stmt.setString(5, d.getComplemento());
            stmt.setString(6, d.getBairro());
            stmt.setString(7, d.getCep());
            stmt.setString(8, d.getCidade());
            stmt.setString(9, d.getEstado());
            stmt.setInt(10, d.getIdDrogaria());

            stmt.execute();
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
            stmt = con.prepareStatement("DELETE FROM tbl_drogaria where idDrogaria = ?");
            stmt.setInt(1, d.getIdDrogaria());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Drogaria removida com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

  
}
