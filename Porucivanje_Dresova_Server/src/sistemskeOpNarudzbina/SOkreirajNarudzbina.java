/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpNarudzbina;

import java.util.ArrayList;
import model.Narudzbina;
import model.OpstiDomenskiObjekat;
import model.Proizvod;
import model.StavkaNarudzbine;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOkreirajNarudzbina extends OpsteIzvrsenjeSO{
    Narudzbina napravljena;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Narudzbina a = (Narudzbina) odo;
        
        boolean kr = bbp.kreirajSlog(a);
        ArrayList<OpstiDomenskiObjekat> listaNarudzbina = bbp.vratiSve(a);
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : listaNarudzbina) {
            Narudzbina k = (Narudzbina) opstiDomenskiObjekat;
            if (
    k.getIdKupac() != null &&
    a.getIdKupac() != null &&
    k.getIdKupac().getIdKupac() == a.getIdKupac().getIdKupac()
){
                napravljena = k;
                for(StavkaNarudzbine s: a.getListaStavki()){
                    s.setIdNarudzbina(napravljena);
                    bbp.kreirajSlog(s);
                }
                
                return true;
            }
        }
        
        return kr;
    }

    public Narudzbina getNapravljena() {
        return napravljena;
    }

    
    
    
}
