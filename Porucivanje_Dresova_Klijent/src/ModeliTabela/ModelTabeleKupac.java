/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeliTabela;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Kupac;
import model.Proizvod;

/**
 *
 * @author Zoki
 */
public class ModelTabeleKupac extends AbstractTableModel {
    private List<Kupac> lista;
    private String[] kolone = {"ime", "prezime", "brojTelefona", "kosrisnickoIme","status"};
    private Kupac izabrani;
    public ModelTabeleKupac(ArrayList<Kupac> lista){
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
        Kupac pr = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return pr.getIme();
                
            case 1:
                return pr.getPrezime();
            case 2:
                return pr.getBrTelefona();
            case 3:
                return pr.getKorisnickoIme();
            case 4:
                return pr.getStatus();
            
            default:
                return "N/a";
        }
    }
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Kupac> getLista() {
        return lista;
    }

    public void setLista(List<Kupac> lista) {
        this.lista = lista;
    }
    
    
}
