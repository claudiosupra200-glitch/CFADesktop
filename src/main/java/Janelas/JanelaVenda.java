package Janelas;

import Model.DrogariaTableModel;
import Model.MedicamentoTableModel;
import Model.ItensVendaTableModel;
import Objeto.Drogaria;
import Objeto.ItensVenda;
import Objeto.Medicamento;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JanelaVenda extends javax.swing.JFrame {
    
    DrogariaTableModel modelD = new DrogariaTableModel();
    MedicamentoTableModel modelM = new MedicamentoTableModel();
    ItensVendaTableModel modelI = new ItensVendaTableModel();
    private Objeto.Venda vendaExistente;
    
    public JanelaVenda() {
        Janelas.StyleConfig.apply();
        initComponents();
        Janelas.StyleConfig.setupWindow(this);
        
        carregarDrogarias();
        modelM.recarregaTabela();
        
        jTItensVendas.setModel(modelI);
        
        jCDrogaria.addActionListener(e -> atualizarTabelaMedicamentos());
    }

    public JanelaVenda(Objeto.Venda v) {
        this();
        this.vendaExistente = v;
        if (v != null) {
            jTFormaPagamento.setText(v.getFormaPagamento());
            jCDrogaria.setSelectedItem(v.getNomeDrogaria());
            jCDrogaria.setEnabled(false);
            jButton1.setEnabled(false); // Vender
            jButton3.setEnabled(false); // Adicionar
            modelI.recarregaTabela(v.getCodigoNotaVenda());
            jLTotal.setText(String.format("%.2f", v.getTotalVenda()));
        }
    }
    
    private void carregarDrogarias() {
        modelD.recarregaTabela();
        jCDrogaria.removeAllItems();
        for (Drogaria d : modelD.dados) {
            jCDrogaria.addItem(d.getNomeDrogaria());
        }
    }
    
    private void atualizarTabelaMedicamentos() {
        DefaultTableModel tableModel = new DefaultTableModel(
                new String[]{"Nome", "Estoque", "Valor Venda"}, 0
        );
        
        for (Medicamento m : modelM.dados) {
            tableModel.addRow(new Object[]{
                m.getNomeMedicamento(),
                m.getQtdEstoqueMedicamento(),
                m.getValorVendaMedicamento()
            });
        }
        
        jTMedicamentos.setModel(tableModel);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jCDrogaria = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTMedicamentos = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTItensVendas = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLTotal = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jBVerInfo = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jTFormaPagamento = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Drogaria:");

        jTMedicamentos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Nome", "Estoque", "Valor Venda"}
        ));
        jScrollPane1.setViewportView(jTMedicamentos);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCDrogaria, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jCDrogaria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Venda");

        jTItensVendas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Item", "Qtd", "Unit", "Total"}
        ));
        jScrollPane2.setViewportView(jTItensVendas);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Total:");

        jLTotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLTotal.setText("0.00");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLTotal)
                        .addGap(164, 164, 164)))
                .addGap(12, 12, 12))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLTotal))
                .addGap(24, 24, 24))
        );

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setText("Vender");
        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton2.setText("Cancelar");
        jButton2.addActionListener(evt -> this.dispose());

        jButton3.setText("Adicionar");
        jButton3.addActionListener(evt -> jButton3ActionPerformed(evt));

        jBVerInfo.setText("Ver Informações");
        jBVerInfo.addActionListener(evt -> {
            if (vendaExistente != null) {
                new JanelaInformacoesVenda(vendaExistente).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Esta venda ainda não foi salva!");
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Pagamento:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTFormaPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jBVerInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jTFormaPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBVerInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        if (jTMedicamentos.getSelectedRow() != -1) {
            Medicamento m = modelM.pegaDadosLinha(jTMedicamentos.getSelectedRow());
            ItensVenda iv = new ItensVenda();
            
            iv.setCodigoMedicamento(m.getCodigoMedicamento());
            String qtdStr = JOptionPane.showInputDialog("Quantidade do Medicamento");
            if (qtdStr != null && !qtdStr.isEmpty()) {
                iv.setQtdMedicamento(Integer.parseInt(qtdStr));
                iv.setValorUnitMedicamento(m.getValorVendaMedicamento());
                iv.setValorTotMedicamento(m.getValorVendaMedicamento() * iv.getQtdMedicamento());
                modelI.addLinha(iv);
                atualizarTotal();
            }
        }
    }

    private void atualizarTotal() {
        double total = 0;
        for (int i = 0; i < modelI.getRowCount(); i++) {
            total += (Double) modelI.getValueAt(i, 3);
        }
        jLTotal.setText(String.format("%.2f", total));
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        Objeto.Venda venda = new Objeto.Venda();
        DAO.VendaDAO dao = new DAO.VendaDAO();
        DAO.ItensVendaDAO daoItens = new DAO.ItensVendaDAO();
        
        venda.setFormaPagamentoVenda(jTFormaPagamento.getText());
        venda.setDataVenda(new java.sql.Date(System.currentTimeMillis()));
        venda.setStatusVenda("CONCLUIDA");
        
        String nomeSelecionado = (String) jCDrogaria.getSelectedItem();
        for (Drogaria d : modelD.dados) {
            if (d.getNomeDrogaria().equals(nomeSelecionado)) {
                venda.setCodigoDrogaria(d.getCodigoDrogaria());
                break;
            }
        }
        
        int idVenda = dao.create(venda);
        
        if (idVenda != -1) {
            for (int i = 0; i < modelI.getRowCount(); i++) {
                ItensVenda item = modelI.pegaDadosLinha(i);
                item.setCodigoNotaVenda(idVenda);
                daoItens.create(item);
            }
            JOptionPane.showMessageDialog(this, "Venda realizada com sucesso!");
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao realizar venda.");
        }
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jBVerInfo;
    private javax.swing.JComboBox<String> jCDrogaria;
    private javax.swing.JLabel jLTotal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTMedicamentos;
    private javax.swing.JTextField jTFormaPagamento;
    private javax.swing.JTable jTItensVendas;
}
