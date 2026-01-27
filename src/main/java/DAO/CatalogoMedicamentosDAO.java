/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.util.List;

/**
 *
 * @author claudio.ncjunior
 */
public class CatalogoMedicamentosDAO {
    
    public List<CatalogoMedicamentos> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<CatalogoMedicamentos> compras = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM tbl_compras");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("idCompra"));
                c.setNumeroNotaFiscal(rs.getInt("numeroNotaFiscal"));
                c.setDataCompra(rs.getString("dataCompra"));
                c.setDataEntrega(rs.getString("dataEntrega"));
                c.setTotalNota(rs.getString("totalNota"));
                c.setFormaPagamento(rs.getString("formaPagamento"));
                compras.add(c);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados" + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }

        return compras;
    }
    
}
