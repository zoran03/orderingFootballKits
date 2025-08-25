/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpAdresa;

import java.util.ArrayList;
import model.Adresa;
import model.Kupac;
import model.OpstiDomenskiObjekat;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOvratiAdresuPoID extends OpsteIzvrsenjeSO{
    Adresa ulogovana;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Adresa a = (Adresa) odo;
        ArrayList<OpstiDomenskiObjekat> listaAdresa = bbp.vratiSve(a);
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : listaAdresa) {
            Adresa k = (Adresa) opstiDomenskiObjekat;
            if((k.getIdAdresa()== 0 ? a.getIdAdresa()== 0 : k.getIdAdresa() == a.getIdAdresa() )){
                ulogovana = k;
                
                return true;
            }
        }
        return true;
    }

    public Adresa getUlogovana() {
        return ulogovana;
    }
    
    
}
