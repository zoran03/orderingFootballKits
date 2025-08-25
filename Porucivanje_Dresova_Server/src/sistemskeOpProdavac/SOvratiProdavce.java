/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpProdavac;

import java.util.ArrayList;
import model.OpstiDomenskiObjekat;
import model.Prodavac;
import model.Proizvod;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOvratiProdavce extends OpsteIzvrsenjeSO{
    private ArrayList<OpstiDomenskiObjekat> lista;
    private ArrayList<Prodavac> listaProdavaca;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Prodavac p = (Prodavac) odo;
        lista = bbp.vratiSve(p);
        return true;
    }
    public ArrayList<Prodavac> getListaProdavaca() {
        listaProdavaca = new ArrayList<>();
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : lista) {
            listaProdavaca.add((Prodavac) opstiDomenskiObjekat);
        }
        
        return listaProdavaca;
    }
    
}
