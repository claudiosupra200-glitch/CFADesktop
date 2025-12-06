/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BD.Conexao;
import Objeto.ItensCompra;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ItensComprasDAO {


    public List<ItensCompra> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<ItensCompra> itens = new ArrayList<>();

        try {
            stmt = con.prepareStatement("""
                                        SELECT
                                            ic.idItemCompra,
                                            ic.idMedicamento,
                                            m.descricao AS descricaoMedicamento,
                                            ic.quantidade,
                                            ic.valorUnitario,
                                            ic.valorTotal
                                        FROM tbl_itensCompras ic
                                        INNER JOIN tbl_medicamento m
                                            ON ic.idMedicamento = m.idMedicamento;""");
            rs = stmt.executeQuery();

            while (rs.next()) {
                ItensCompra ic = new ItensCompra();
                
                ic.setIdItemCompra(rs.getInt("idItemCompra"));
                ic.setIdMedicamento(rs.getInt("idMedicamento"));
                ic.setDescricao(rs.getString("descricao"));
                ic.setQuantidade(rs.getInt("quantidade"));
                ic.setValorUnitario(rs.getDouble("valorUnitario"));
                ic.setValorTotal(rs.getDouble("valorTotal"));
                itens.add(ic);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }

        return itens;
    }

   
    public void create(ItensCompra ic) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        PreparedStatement stmtupdate = null;

        try {
            stmt = con.prepareStatement(
                    "INSERT INTO tbl_itensCompras (quantidade, valorUnitario, valorTotal, idCompra, idMedicamento) "
                    + "VALUES (?,?,?,?,?)"
            );

            stmt.setInt(1, ic.getQuantidade());
            stmt.setDouble(2, ic.getValorUnitario());
            stmt.setDouble(3, ic.getValorTotal());
            stmt.setInt(4, ic.getIdCompra());
            stmt.setInt(5, ic.getIdMedicamento());

            stmt.execute();
            
            stmtupdate = con.prepareStatement("UPDATE tbl_medicamento SET quantidadeEstoque = quantidadeEstoque + ? WHERE idMedicamento = ?");
            
            stmtupdate.setInt(1, ic.getQuantidade());
            stmtupdate.setInt(2, ic.getIdMedicamento());
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Item de compra cadastrado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    
    public void update(ItensCompra ic) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement(
                    "UPDATE tbl_itensCompras SET quantidade = ?, valorUnitario = ?, valorTotal = ?, "
                    + "idCompra = ?, idMedicamento = ? WHERE idItensCompra = ?"
            );

            stmt.setInt(1, ic.getQuantidade());
            stmt.setDouble(2, ic.getValorUnitario());
            stmt.setDouble(3, ic.getValorTotal());
            stmt.setInt(4, ic.getIdCompra());
            stmt.setInt(5, ic.getIdMedicamento());
            stmt.setInt(6, ic.getIdItemCompra());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Item atualizado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    
    public void delete(ItensCompra ic) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("DELETE FROM tbl_itensCompras WHERE idItensCompra = ?");
            stmt.setInt(1, ic.getIdItemCompra());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Item removido com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }
}
