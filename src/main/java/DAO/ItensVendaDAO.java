///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package DAO;
//
//import BD.Conexao;
//import Objeto.ItensVenda;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//import javax.swing.JOptionPane;
//
///**
// *
// * @author arthur.mpenteado
// */
//public class ItensVendaDAO {
//
//    public List<ItensVenda> read() {
//        Connection con = Conexao.getConnection();
//        PreparedStatement stmt = null;
//        ResultSet rs = null;
//        List<ItensVenda> ItensVenda = new ArrayList<>();
//
//        try {
//            stmt = con.prepareStatement("SELECT * FROM tbl_itensVenda");
//            rs = stmt.executeQuery();
//
//            while (rs.next()) {
//                ItensVenda iv = new ItensVenda();
//                iv.setDatavenda(rs.getDate("dataVenda"));
//                iv.setDataEntrega(rs.getDate("dataEntrega"));
//                iv.setTotalNota(rs.getBigDecimal("totalNota"));
//                iv.setFormaPagamento(rs.getString("formaPagamento"));
//                ItensVenda.add(iv);
//            }
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Falha ao obter dados" + e);
//        } finally {
//            Conexao.closeConnection(con, stmt, rs);
//        }
//
//        return ItensVenda;
//    }
//
//    public void create(ItensVenda iv) {
//        Connection con = Conexao.getConnection();
//        PreparedStatement stmt = null;
//
//        try {
//            stmt = con.prepareStatement("INSERT INTO tbl_ItensVenda (dataVenda, dataEntrega, totalNota, formaPagamento) VALUES (?, ?, ?, ?)");
//
//            stmt.setDate(1, new java.sql.Date(iv.getDatavenda().getTime()));
//            stmt.setDate(2, new java.sql.Date(iv.getDataEntrega().getTime()));
//            stmt.setBigDecimal(3, iv.getTotalNota());
//            stmt.setString(4, iv.getFormaPagamento());
// 
//            stmt.execute();
//            JOptionPane.showMessageDialog(null, "Item cadastrado com sucesso!");
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
//        } finally {
//            Conexao.closeConnection(con, stmt);
//        }
//    }
//
//    public void updtae(ItensVenda iv) {
//        Connection con = Conexao.getConnection();
//        PreparedStatement stmt = null;
//
//        try {
//            stmt = con.prepareStatement("UPDATE tbl_ItensVenda SET dataVenda = ?, dataEntrega = ?, totalNota = ?, formaPagamento = ?)");
//            stmt.setDate(1, new java.sql.Date(iv.getDatavenda().getTime()));
//            stmt.setDate(2, new java.sql.Date(iv.getDataEntrega().getTime()));
//            stmt.setBigDecimal(3, iv.getTotalNota());
//            stmt.setString(4, iv.getFormaPagamento());
//
//            stmt.execute();
//            JOptionPane.showMessageDialog(null, "Venda atualizada com sucesso!");
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
//        } finally {
//            Conexao.closeConnection(con, stmt);
//        }
//    }
//
//    public void delete(ItensVenda iv) {
//        Connection con = Conexao.getConnection();
//        PreparedStatement stmt = null;
//
//        try {
//            stmt = con.prepareStatement("DELETE FROM tbl_compras where idCompra = ?");
//            stmt.setInt(1, iv.getIdItemVenda());
//
//            stmt.execute();
//            JOptionPane.showMessageDialog(null, "Compra removida com sucesso!");
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Falha ao remover: " + e);
//        } finally {
//            Conexao.closeConnection(con, stmt);
//        }
//    }
//}
//
//
