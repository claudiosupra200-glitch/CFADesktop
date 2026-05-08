package DAO;

import BD.Conexao;
import Objeto.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    public List<Usuario> read() {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Usuario> usuarios = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM Usuario");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setCodigoUsuario(rs.getInt("codigoUsuario"));
                u.setStatusUsuario(rs.getString("statusUsuario"));
                u.setNomeUsuario(rs.getString("nomeUsuario"));
                u.setLoginUsuario(rs.getString("loginUsuario"));
                u.setSenhaUsuario(rs.getString("senhaUsuario"));
                u.setEmailUsuario(rs.getString("emailUsuario"));
                u.setTipoUsuario(rs.getString("tipoUsuario"));
                u.setImagemUsuario(rs.getString("imagemUsuario"));
                usuarios.add(u);
            }
            return usuarios;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao obter dados: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return null;
    }

    public void create(Usuario u) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO Usuario (nomeUsuario, loginUsuario, senhaUsuario, emailUsuario, tipoUsuario, imagemUsuario) VALUES (?,?,?,?,?,?)");
            stmt.setString(1, u.getNomeUsuario());
            stmt.setString(2, u.getLoginUsuario());
            stmt.setString(3, u.getSenhaUsuario());
            stmt.setString(4, u.getEmailUsuario());
            stmt.setString(5, u.getTipoUsuario());
            stmt.setString(6, u.getImagemUsuario());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void update(Usuario u) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Usuario SET nomeUsuario = ?, loginUsuario = ?, senhaUsuario = ?, emailUsuario = ?, tipoUsuario = ?, statusUsuario = ?, imagemUsuario = ? WHERE codigoUsuario = ?");
            stmt.setString(1, u.getNomeUsuario());
            stmt.setString(2, u.getLoginUsuario());
            stmt.setString(3, u.getSenhaUsuario());
            stmt.setString(4, u.getEmailUsuario());
            stmt.setString(5, u.getTipoUsuario());
            stmt.setString(6, u.getStatusUsuario());
            stmt.setString(7, u.getImagemUsuario());
            stmt.setInt(8, u.getCodigoUsuario());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuário atualizado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public void delete(Usuario u) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE Usuario SET statusUsuario = 'INATIVO' WHERE codigoUsuario = ?");
            stmt.setInt(1, u.getCodigoUsuario());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuário inativado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao inativar: " + e);
        } finally {
            Conexao.closeConnection(con, stmt);
        }
    }

    public boolean login(String user, String pass) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        boolean result = false;

        try {
            stmt = con.prepareStatement("SELECT * FROM Usuario WHERE loginUsuario = ? AND senhaUsuario = ? AND statusUsuario = 'ATIVO'");
            stmt.setString(1, user);
            stmt.setString(2, pass);
            rs = stmt.executeQuery();

            if (rs.next()) {
                result = true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao realizar login: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return result;
    }

    public Usuario verificaUsuario(String login) {
        Connection con = Conexao.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Usuario u = null;

        try {
            stmt = con.prepareStatement("SELECT * FROM Usuario WHERE loginUsuario = ? AND statusUsuario = 'ATIVO'");
            stmt.setString(1, login);
            rs = stmt.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setCodigoUsuario(rs.getInt("codigoUsuario"));
                u.setStatusUsuario(rs.getString("statusUsuario"));
                u.setNomeUsuario(rs.getString("nomeUsuario"));
                u.setLoginUsuario(rs.getString("loginUsuario"));
                u.setSenhaUsuario(rs.getString("senhaUsuario"));
                u.setEmailUsuario(rs.getString("emailUsuario"));
                u.setTipoUsuario(rs.getString("tipoUsuario"));
                u.setImagemUsuario(rs.getString("imagemUsuario"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar usuário: " + e);
        } finally {
            Conexao.closeConnection(con, stmt, rs);
        }
        return u;
    }
}
