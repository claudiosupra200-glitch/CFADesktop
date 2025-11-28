/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import BD.Conexao;
import java.sql.Connection;
import Objeto.ItensCompras; 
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
public class ItensComprasDAO {
        
    
    public List<ItensComprasDAO> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<ItensComprasDAO> compras = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM tbl_compras");
            rs = stmt.executeQuery();

            while (rs.next()) {
                ItensCompras ic = new ItensCompras();
                ic.setIdItemCompra(rs.getInt("iditemCompra"));
                ic.setIdCompra(rs.getInt("idcompra"));
                ic.setIdMedicamento(rs.getInt("idmedicamento"));
                ic.setQuantidade(rs.getInt("quantidadeitem"));
                ic.setValorUnitario(rs.getDouble("valor unitario"));
                ic.setValoTotal(rs.getDouble("valor total"));
                ItensCompras.add(ic);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados" + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }

        return ItensCompras;
    }

    public void create(ItensComprasDAO c) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO tbl_compras (numeroNotaFiscal, dataCompra, dataEntrega, totalNota, formaPagamento, VALUES (?,?,?,?,?)");
            stmt.setInt(1, c.getNumeroNotaFiscal());
            stmt.setString(2, c.getDataCompra());
            stmt.setString(3, c.getDataEntrega());
            stmt.setString(4, c.getTotalNota());
            stmt.setString(5, c.getFormaPagamento());
           
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Compra cadastrada com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void updtae(Compra c) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE tbl_compras SET numeroNotaFisca = ?, dataCompra = ?, totalNota = ?, formaPagamento = ?, WHERE idCompra = ?)");
            stmt.setInt(1, c.getNumeroNotaFiscal());
            stmt.setString(2, c.getDataCompra());
            stmt.setString(3, c.getDataEntrega());
            stmt.setString(4, c.getTotalNota());
            stmt.setString(5, c.getFormaPagamento());
            stmt.setInt(6, c.getIdCompra());
           
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Compra atualizada com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Compra c) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("DELETE FROM tbl_compras where idCompra = ?");
            stmt.setInt(1, c.getIdCompra());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Compra removida com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao remover: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    private void setIdItemCompra(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


}
