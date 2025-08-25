/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpKupac;

import java.util.ArrayList;
import model.Kupac;
import model.OpstiDomenskiObjekat;
import model.Proizvod;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOvratiKupce extends OpsteIzvrsenjeSO{
    private ArrayList<OpstiDomenskiObjekat> lista;
    private ArrayList<Kupac> listaKupaca;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Kupac k = (Kupac) odo;
        lista = bbp.vratiSve(k);
        return true;
    }

    public ArrayList<Kupac> getListaKupaca() {
        listaKupaca = new ArrayList<>();
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : lista) {
            listaKupaca.add((Kupac) opstiDomenskiObjekat);
        }
        return listaKupaca;
    }

    
    
    
}
