package Janelas;

import Objeto.Fornecedor;
import DAO.FornecedorDAO;
import Model.FornecedorTableModel;
import javax.swing.*;
import java.awt.*;

public class JanelaFornecedor extends javax.swing.JFrame {
    FornecedorTableModel modelo;

    public JanelaFornecedor() {
        Janelas.StyleConfig.apply();
        initComponents();
        Janelas.StyleConfig.setupWindow(this);
    }
    
    public JanelaFornecedor(FornecedorTableModel modelo) {
        this();
        this.modelo = modelo; 
        
        jBUpload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                String path = Janelas.ImageSelector.selectImage();
                if (path != null) jTImagemFor.setText(path);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new JLabel("Cadastro de Fornecedor");
        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 24));
        jLabel1.setHorizontalAlignment(SwingConstants.CENTER);

        jLabel2 = new JLabel("Nome:");
        jLabel4 = new JLabel("CNPJ:");
        jLabel5 = new JLabel("Insc. Estadual:");
        jLabel6 = new JLabel("Rua:");
        jLabel3 = new JLabel("Número:");
        jLabel7 = new JLabel("Bairro:");
        jLabel8 = new JLabel("Cidade:");
        jLabel13 = new JLabel("Estado:");
        jLabel12 = new JLabel("Complemento:");
        jLabel14 = new JLabel("CEP:");
        jLabel9 = new JLabel("Imagem:");

        jTNomeFor = new JTextField();
        jTCnpjFor = new JTextField();
        jTInscricaoEstadualFor = new JTextField();
        jTRuaFor = new JTextField();
        jTNumeroFor = new JTextField();
        jTBairroFor = new JTextField();
        jTCidadeFor = new JTextField();
        jTEstadorFor = new JTextField();
        jTComplementoFor = new JTextField();
        jTCepFor = new JTextField();
        jTImagemFor = new JTextField();
        jBUpload = new JButton("Selecionar...");
        jBSalvarFor = new JButton("Salvar Fornecedor");

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        jBSalvarFor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBSalvarForActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(50, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel3)
                            .addComponent(jLabel8)
                            .addComponent(jLabel12)
                            .addComponent(jLabel9))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(jTNomeFor)
                            .addComponent(jTCnpjFor)
                            .addComponent(jTInscricaoEstadualFor)
                            .addComponent(jTRuaFor)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTNumeroFor, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)
                                .addComponent(jLabel7)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTBairroFor))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTCidadeFor, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)
                                .addComponent(jLabel13)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTEstadorFor, GroupLayout.PREFERRED_SIZE, 50, GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTComplementoFor, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)
                                .addComponent(jLabel14)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTCepFor, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTImagemFor)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBUpload))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(150, 150, 150)
                                .addComponent(jBSalvarFor, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(50, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTNomeFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTCnpjFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTInscricaoEstadualFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTRuaFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTNumeroFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jTBairroFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTCidadeFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(jTEstadorFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jTComplementoFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14)
                    .addComponent(jTCepFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jTImagemFor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBUpload))
                .addGap(40, 40, 40)
                .addComponent(jBSalvarFor, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }

    private void jBSalvarForActionPerformed(java.awt.event.ActionEvent evt) {
        Fornecedor f = new Fornecedor();
        FornecedorDAO dao = new FornecedorDAO();

        f.setNomeFornecedor(jTNomeFor.getText());
        f.setCnpjFornecedor(jTCnpjFor.getText());
        f.setIeFornecedor(jTInscricaoEstadualFor.getText());
        f.setRuaFornecedor(jTRuaFor.getText());
        f.setNumeroFornecedor(jTNumeroFor.getText());
        f.setBairroFornecedor(jTBairroFor.getText());
        f.setCidadeFornecedor(jTCidadeFor.getText());
        f.setEstadoFornecedor(jTEstadorFor.getText());
        f.setComplementoFornecedor(jTComplementoFor.getText());
        f.setCepFornecedor(jTCepFor.getText());
        f.setImagemFornecedor(jTImagemFor.getText());

        dao.create(f);
        if (modelo != null) {
            modelo.recarregaTabela();
        }
        this.dispose();
    }

    private JButton jBSalvarFor;
    private JButton jBUpload;
    private JLabel jLabel1;
    private JLabel jLabel10;
    private JLabel jLabel11;
    private JLabel jLabel12;
    private JLabel jLabel13;
    private JLabel jLabel14;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JLabel jLabel7;
    private JLabel jLabel8;
    private JLabel jLabel9;
    private JTextField jTBairroFor;
    private JTextField jTCepFor;
    private JTextField jTCidadeFor;
    private JTextField jTCnpjFor;
    private JTextField jTComplementoFor;
    private JTextField jTEstadorFor;
    private JTextField jTImagemFor;
    private JTextField jTInscricaoEstadualFor;
    private JTextField jTNomeFor;
    private JTextField jTNumeroFor;
    private JTextField jTRuaFor;
}
