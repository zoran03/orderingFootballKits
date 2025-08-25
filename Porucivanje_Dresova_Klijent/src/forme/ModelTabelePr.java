/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Proizvod;

/**
 *
 * @author Zoki
 */
public class ModelTabelePr extends AbstractTableModel{
    private List<Proizvod> lista;
    private String[] kolone = {"naziv", "cena"};
    private Proizvod izabrani;

    public ModelTabelePr(List<Proizvod> lista) {
        this.lista = lista;
    }
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return lista.size();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Proizvod pr = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return pr.getNaziv();
                
            case 1:
                return pr.getCena();
            
            default:
                return "N/a";
        }
    }
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Proizvod> getLista() {
        return lista;
    }

    public void setLista(List<Proizvod> lista) {
        this.lista = lista;
    }

    public Proizvod getIzabrani() {
        return izabrani;
    }

    public void setIzabrani(Proizvod izabrani) {
        this.izabrani = izabrani;
    }
    
    
    
}
