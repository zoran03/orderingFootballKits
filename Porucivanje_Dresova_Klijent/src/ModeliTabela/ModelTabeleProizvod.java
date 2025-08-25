/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeliTabela;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Proizvod;

/**
 *
 * @author Zoki
 */
public class ModelTabeleProizvod extends AbstractTableModel {
    private List<Proizvod> lista;
    private String[] kolone = {"id", "naziv", "cena", "velicina", "dostupnaKolicina"};
    private Proizvod izabrani;
    
    public ModelTabeleProizvod(ArrayList<Proizvod> lista) {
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
        Proizvod pr = lista.get(rowIndex);
        switch (columnIndex) {
            
            case 0:
                return pr.getIdProizvod();
                
            case 1:
                return pr.getNaziv();
            case 2:
                return pr.getCena();
            case 3:
                return pr.getVelicina();
            case 4:
                return pr.getDostupnaKolicina();
            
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
    
    
}
