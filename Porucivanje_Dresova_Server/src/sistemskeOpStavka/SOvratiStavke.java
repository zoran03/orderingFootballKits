/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpStavka;

import java.util.ArrayList;
import model.Narudzbina;
import model.OpstiDomenskiObjekat;
import model.StavkaNarudzbine;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOvratiStavke extends OpsteIzvrsenjeSO{
    private ArrayList<OpstiDomenskiObjekat> lista;
    private ArrayList<StavkaNarudzbine> listaStavke;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        StavkaNarudzbine n = (StavkaNarudzbine) odo;
        System.out.println("ID STAVKE IDN JE  "+n.getIdNarudzbina().getIdNarudzbina());
        lista = bbp.vratiSve(n);
        System.out.println("BAZA LISTA JE  "+lista);
        listaStavke = new ArrayList<>();
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : lista) {
            StavkaNarudzbine s = (StavkaNarudzbine) opstiDomenskiObjekat;
            if(s.getIdNarudzbina().getIdNarudzbina() == n.getIdNarudzbina().getIdNarudzbina()){
            listaStavke.add(s);}
        }
        
        return true;
    }
    public ArrayList<StavkaNarudzbine> getListaNarudzbina() {
        System.out.println("Lista stavki je:  "+listaStavke);
        
        return listaStavke;
    }
    
}
