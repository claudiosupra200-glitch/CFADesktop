package Janelas;

import DAO.ItensComprasDAO;
import Objeto.Compra;
import Objeto.ItensCompra;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class JanelaInformacoesCompra extends javax.swing.JFrame {

    public JanelaInformacoesCompra(Compra compra) {
        Janelas.StyleConfig.apply();
        initComponents();
        Janelas.StyleConfig.setupWindow(this);
        
        preencherDados(compra);
    }

    private void preencherDados(Compra c) {
        jLID.setText(String.valueOf(c.getCodigoNotaCompra()));
        jLFornecedor.setText(c.getNomeFornecedor());
        jLData.setText(c.getDataCompra().toString());
        jLTotal.setText(String.format("%.2f", c.getTotalCompra()));
        jLStatus.setText(c.getStatusCompra());
        jLPagamento.setText(c.getFormaPagamento());

        DefaultTableModel model = (DefaultTableModel) jTItens.getModel();
        model.setRowCount(0);

        ItensComprasDAO dao = new ItensComprasDAO();
        List<ItensCompra> itens = dao.readByNota(c.getCodigoNotaCompra());

        for (ItensCompra item : itens) {
            model.addRow(new Object[]{
                item.getNomeMedicamento(),
                item.getQtdMedicamento(),
                String.format("%.2f", item.getValorUnitMedicamento()),
                String.format("%.2f", item.getValorTotMedicamento())
            });
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel("DETALHES DA COMPRA");
        jLabel2 = new javax.swing.JLabel("ID:");
        jLabel3 = new javax.swing.JLabel("Fornecedor:");
        jLabel4 = new javax.swing.JLabel("Data:");
        jLabel5 = new javax.swing.JLabel("Total:");
        jLabel6 = new javax.swing.JLabel("Status:");
        jLabel7 = new javax.swing.JLabel("Pagamento:");

        jLID = new javax.swing.JLabel();
        jLFornecedor = new javax.swing.JLabel();
        jLData = new javax.swing.JLabel();
        jLTotal = new javax.swing.JLabel();
        jLStatus = new javax.swing.JLabel();
        jLPagamento = new javax.swing.JLabel();

        jScrollPane1 = new javax.swing.JScrollPane();
        jTItens = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jTItens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Medicamento", "Qtd", "Vlr Unit", "Vlr Tot"}
        ));
        jScrollPane1.setViewportView(jTItens);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLID, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(jLFornecedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(50, 50, 50)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLTotal, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(jLStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLPagamento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 550, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLID)
                    .addComponent(jLabel5)
                    .addComponent(jLTotal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLFornecedor)
                    .addComponent(jLabel6)
                    .addComponent(jLStatus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLData)
                    .addComponent(jLabel7)
                    .addComponent(jLPagamento))
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    private javax.swing.JLabel jLData;
    private javax.swing.JLabel jLFornecedor;
    private javax.swing.JLabel jLID;
    private javax.swing.JLabel jLPagamento;
    private javax.swing.JLabel jLStatus;
    private javax.swing.JLabel jLTotal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTItens;
}
