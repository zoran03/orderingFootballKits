/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeliTabela;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Kupac;
import model.Narudzbina;

/**
 *
 * @author Zoki
 */
public class ModelTabeleNarudzbina extends AbstractTableModel {

    private List<Narudzbina> lista;
    private String[] kolone = {"id", "datum", "ukupanIznos", "Kupac"};
    private Narudzbina izabrani;
    public ModelTabeleNarudzbina(ArrayList<Narudzbina> lista){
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
        Narudzbina pr = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return pr.getIdNarudzbina();
                
            case 1:
                return pr.getDatumNarudzbine();
            case 2:
                return pr.getUkupanIznos();
            case 3:
                return pr.getIdKupac().getIme();
            
            
            default:
                return "N/a";
        }
    }
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Narudzbina> getLista() {
        return lista;
    }

    public void setLista(List<Narudzbina> lista) {
        this.lista = lista;
    }
    
}
