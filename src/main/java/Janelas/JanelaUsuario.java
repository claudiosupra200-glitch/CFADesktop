package Janelas;

import DAO.UsuarioDAO;
import Model.UsuarioTableModel;
import Objeto.Usuario;
import javax.swing.*;
import java.awt.*;

public class JanelaUsuario extends javax.swing.JFrame {

    UsuarioTableModel modelo = new UsuarioTableModel();

    public JanelaUsuario() {
        Janelas.StyleConfig.apply();
        initComponents();
        Janelas.StyleConfig.setupWindow(this);
        
        jTUsuario.setModel(modelo);
        modelo.recarregaTabela();
        
        jCTipo.removeAllItems();
        jCTipo.addItem("Usuário");
        jCTipo.addItem("Admin");
        
        jBUpload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                String path = Janelas.ImageSelector.selectImage();
                if (path != null) jTImagem.setText(path);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new JLabel("CADASTRO DE USUÁRIO");
        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 24));
        jLabel1.setHorizontalAlignment(SwingConstants.CENTER);

        jLabel2 = new JLabel("NOME:");
        jLabel4 = new JLabel("LOGIN:");
        jLabel3 = new JLabel("SENHA:");
        jLabel5 = new JLabel("EMAIL:");
        jLabel6 = new JLabel("IMAGEM:");
        
        jTNome = new JTextField();
        jTLogin = new JTextField();
        jPSenha = new JPasswordField();
        jTEmail = new JTextField();
        jTImagem = new JTextField();
        
        jBUpload = new JButton("Selecionar...");
        jBCadastrar = new JButton("CADASTRAR");
        jBAlterar = new JButton("ALTERAR");
        jBExcluir = new JButton("EXCLUIR");
        
        jCTipo = new JComboBox<>();
        jTUsuario = new JTable();
        jScrollPane1 = new JScrollPane(jTUsuario);

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        jBCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBCadastrarActionPerformed(evt);
            }
        });

        jBAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBAlterarActionPerformed(evt);
            }
        });

        jBExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBExcluirActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6))
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(jTNome)
                                    .addComponent(jTLogin)
                                    .addComponent(jPSenha)
                                    .addComponent(jTEmail)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jTImagem, GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jBUpload))))
                            .addComponent(jCTipo, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jBCadastrar, GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jBAlterar, GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jBExcluir, GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)))
                .addContainerGap())
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTNome, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jTLogin, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jPSenha, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jTEmail, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jTImagem, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBUpload))
                        .addGap(20, 20, 20)
                        .addComponent(jCTipo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                            .addComponent(jBCadastrar, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBAlterar, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBExcluir, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }

    private void jBCadastrarActionPerformed(java.awt.event.ActionEvent evt) {
        Usuario u = new Usuario();
        UsuarioDAO dao = new UsuarioDAO();
        try {
            u.setSenhaHashUsuario(new String(jPSenha.getPassword()).trim());
            u.setNomeUsuario(jTNome.getText().trim());
            u.setLoginUsuario(jTLogin.getText().trim());
            u.setEmailUsuario(jTEmail.getText());
            u.setTipoUsuario(jCTipo.getSelectedItem().toString());
            u.setImagemUsuario(jTImagem.getText());
            dao.create(u);
            modelo.recarregaTabela();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "Erro ao cadastrar usuário.");
        }
    }

    private void jBExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        if (jTUsuario.getSelectedRow() != -1){
            Usuario u = modelo.pegaDadosLinha(jTUsuario.getSelectedRow());
            UsuarioDAO dao = new UsuarioDAO();
            dao.delete(u);
            modelo.recarregaTabela();
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um Usuário!");
        }
    }

    private void jBAlterarActionPerformed(java.awt.event.ActionEvent evt) {
        int linhaSelecionada = jTUsuario.getSelectedRow();
        if (linhaSelecionada != -1){
            Usuario u = modelo.pegaDadosLinha(linhaSelecionada);
            u.setNomeUsuario(jTNome.getText().trim());
            u.setLoginUsuario(jTLogin.getText().trim());
            u.setSenhaHashUsuario(String.valueOf(jPSenha.getPassword()).trim());
            u.setEmailUsuario(jTEmail.getText());
            u.setTipoUsuario(jCTipo.getSelectedItem().toString());
            u.setImagemUsuario(jTImagem.getText());
            UsuarioDAO dao = new UsuarioDAO();
            dao.update(u);
            modelo.recarregaTabela();
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um usuário");
        }
    }

    private JButton jBAlterar;
    private JButton jBCadastrar;
    private JButton jBExcluir;
    private JButton jBUpload;
    private JComboBox<String> jCTipo;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JPasswordField jPSenha;
    private JScrollPane jScrollPane1;
    private JTextField jTLogin;
    private JTextField jTNome;
    private JTextField jTEmail;
    private JTextField jTImagem;
    private JTable jTUsuario;
}
