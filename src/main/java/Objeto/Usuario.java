package Objeto;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Usuario {

    private int codigoUsuario;
    private String statusUsuario;
    private String nomeUsuario;
    private String loginUsuario;
    private String senhaUsuario;
    private String emailUsuario;
    private String tipoUsuario;
    private String imagemUsuario;
    private String senhaHashUsuario;
    
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public int getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(int codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public String getStatusUsuario() {
        return statusUsuario;
    }

    public void setStatusUsuario(String statusUsuario) {
        this.statusUsuario = statusUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getLoginUsuario() {
        return loginUsuario;
    }

    public void setLoginUsuario(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }

    public String getSenhaUsuario() {
        return senhaUsuario;
    }

    public void setSenhaUsuario(String senhaUsuario) {
        this.senhaUsuario = senhaUsuario;
    }
    
    public String getSenhaHashUsuario() {
        return senhaHashUsuario;
    }

    public void setSenhaHashUsuario(String senha) {
        this.senhaUsuario = senha;
    }

     public boolean verificarSenha(String senhaDigitada){
        return encoder.matches(senhaDigitada, this.senhaUsuario);
    }

    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getImagemUsuario() {
        return imagemUsuario;
    }

    public void setImagemUsuario(String imagemUsuario) {
        this.imagemUsuario = imagemUsuario;
    }

    @Override
    public String toString() {
        return nomeUsuario;
    }
}
