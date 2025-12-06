///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package Model;
//
//import DAO.ItensVendaDAO;
//import Objeto.ItensVenda;
//import java.math.BigDecimal;
//import java.util.ArrayList;
//import java.util.List;
//import javax.swing.table.AbstractTableModel;
//
///**
// *
// * @author arthur.mpenteado
// */
//public class ItensVendaTableModel {
//    public class ItensCompraTableModel extends AbstractTableModel {
//
//    private final List<ItensVenda> dados = new ArrayList<>();
//    private String[] colunas = {"dataVenda", "dataEntrega", "totalNota", "formaPagamento" };
//
//    @Override
//    public String getColumnName(int column) {
//        return colunas[column];
//    }
//
//    @Override
//    public int getRowCount() {
//        return dados.size();
//    }
//
//    @Override
//    public int getColumnCount() {
//        return colunas.length;
//    }
//
//    @Override
//    public Object getValueAt(int linha, int coluna) {
//        switch (coluna) {
//
//            case 0:
//                return dados.get(linha).getDatavenda();
//            case 1:
//                return dados.get(linha).getDataEntrega();
//            case 2:
//                return dados.get(linha).getTotalNota();
//            case 3:
//                return dados.get(linha).getFormaPagamento();
//        }
//        return null;
//    }
//
//    @Override
//    public void setValueAt(Object valor, int linha, int coluna) {
//        switch (coluna) {
//            case 1:
//                dados.get(linha).setDatavenda(java.sql.Date.valueOf((String) valor));
//                break;
//            case 2:
//                dados.get(linha).setDataEntrega(java.sql.Date.valueOf((String) valor));
//                break;
//            case 3:
//                dados.get(linha).setTotalNota(new BigDecimal((String) valor));
//                break;
//            case 4:
//                dados.get(linha).setFormaPagamento((String) valor);
//        }
//        this.fireTableRowsUpdated(linha, linha);
//    }
//
//    public void addLinha(ItensVenda iv) {
//        this.dados.add(iv);
//        this.fireTableDataChanged();
//    }
//
//    public void removeLinha(int linha) {
//        this.dados.remove(linha);
//        this.fireTableRowsDeleted(linha, linha);
//    }
//
//    public ItensVenda pegaDadosLinha(int linha) {
//        return dados.get(linha);
//    }
//
//    private void lerDados() {
//        ItensVendaDAO dao = new ItensVendaDAO();
//
//        for (ItensVenda iv : dao.read()) {
//            this.addLinha(iv);
//
//        }
//        this.fireTableDataChanged();
//    }
//
//    public void recarregaTabela() {
//        this.dados.clear();
//        lerDados();
//        this.fireTableDataChanged();
//    }
//}
//
//    
//    
//}
