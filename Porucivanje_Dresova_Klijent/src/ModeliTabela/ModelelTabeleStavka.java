/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeliTabela;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Kupac;
import model.StavkaNarudzbine;

/**
 *
 * @author Zoki
 */
public class ModelelTabeleStavka extends AbstractTableModel {
    private List<StavkaNarudzbine> lista;
    private String[] kolone = {"rb", "velicina", "iznos", "naziv"};
    
    public ModelelTabeleStavka(ArrayList<StavkaNarudzbine> lista){
        this.lista = lista;
    }
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaNarudzbine pr = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return pr.getRb();
                
            case 1:
                return pr.getVelicina();
            case 2:
                return pr.getIznos();
            case 3:
                return pr.getIdProizvod().getNaziv();
            
            
            default:
                return "N/a";
        }
    }
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<StavkaNarudzbine> getLista() {
        return lista;
    }

    public void setLista(List<StavkaNarudzbine> lista) {
        this.lista = lista;
    }
}
