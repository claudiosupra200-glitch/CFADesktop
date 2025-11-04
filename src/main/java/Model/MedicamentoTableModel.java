/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import DAO.MedicamentoDAO;
import Objeto.Medicamento;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author claudio.ncjunior
 */
public class MedicamentoTableModel extends AbstractTableModel {

    private List<Medicamento> dados = new ArrayList<>();
    private String[] colunas = {"IdMedicamento", "Descrição", "DataUltimaCompra", "ValorCusto", "ValorVenda"};

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public int getRowCount() {
        return dados.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        switch (coluna) {
            case 0:
                return dados.get(linha).getIdMedicamento();

            case 1:
                return dados.get(linha).getDescricao();
            case 2:
                return dados.get(linha).getDataUltimaCompra();
            case 3:
                return dados.get(linha).getQuantidadeEstoque();
            case 4:
                return dados.get(linha).getValorCusto();
            case 5:
                return dados.get(linha).getValorVenda();
        }
        return null;
    }
        @Override
        public void setValueAt(Object valor, int linha, int coluna){
    switch (coluna) {

                case 0:
                    dados.get(linha).setIdMedicamento(Integer.parseInt((String) valor));
                    break;
                case 1:
                    dados.get(linha).setDescricao((String) valor);
                case 2:
                    dados.get(linha).setDataUltimaCompra((String) valor);
                    break;
                case 3:
                    dados.get(linha).setQuantidadeEstoque(Integer.parseInt((String) valor));
                    break;
                case 4:
                    dados.get(linha).setValorCusto(Double.parseDouble((String) valor));
                    break;
                case 5:
                    dados.get(linha).setValorVenda(Double.parseDouble((String) valor));
                    break;
            }
            this.fireTableRowsUpdated(linha, linha);
        }
        
        public void addLinha(Medicamento m) {
        this.dados.add(m);
        this.fireTableDataChanged();
    }

    public void removeLinha(int linha) {
        this.dados.remove(linha);
        this.fireTableRowsDeleted(linha, linha);
    }

    public Medicamento pegaDadosLinha(int linha) {
        return dados.get(linha);
    }
    private void lerDados(){
        MedicamentoDAO mdao = new MedicamentoDAO();
        
        for (Medicamento m : mdao.read()){
            this.addLinha(m);
            
        }
        this.fireTableDataChanged();
    }
    
    public void recarregaTabela(){
        this.dados.clear();
        lerDados();
        this.fireTableDataChanged();
    }

    }
