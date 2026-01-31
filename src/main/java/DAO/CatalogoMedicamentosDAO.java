/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BD.Conexao;
import java.util.List;
import Objeto.CatalogoMedicamentos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author claudio.ncjunior
 */
public class CatalogoMedicamentosDAO {
    
    public List<CatalogoMedicamentos> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<CatalogoMedicamentos> catalogo = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM catalogoMedicamentos");
            rs = stmt.executeQuery();

            while (rs.next()) {
                CatalogoMedicamentos cat = new CatalogoMedicamentos();
                cat.setIdMedicamento(rs.getInt("idMedicamento"));
                cat.setDescricao(rs.getString("descricao"));
                cat.setValorCusto(rs.getDouble("valorCusto"));
                cat.setIdfornecedor(rs.getInt("idfornecedor"));
                catalogo.add(cat);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados" + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }

        return catalogo;
    }
    
}
