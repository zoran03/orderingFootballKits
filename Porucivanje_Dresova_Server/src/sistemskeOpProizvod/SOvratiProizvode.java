/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpProizvod;

import java.util.ArrayList;
import java.util.List;
import model.OpstiDomenskiObjekat;
import model.Proizvod;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOvratiProizvode extends OpsteIzvrsenjeSO{
    private ArrayList<OpstiDomenskiObjekat> lista;
    private ArrayList<Proizvod> listaProizvoda;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Proizvod p = (Proizvod) odo;
        lista = bbp.vratiSve(p);
        return true;
    }

    public ArrayList<Proizvod> getListaProizvoda() {
        listaProizvoda = new ArrayList<>();
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : lista) {
            listaProizvoda.add((Proizvod) opstiDomenskiObjekat);
        }
        
        return listaProizvoda;
    }

    
    
    
    
}
