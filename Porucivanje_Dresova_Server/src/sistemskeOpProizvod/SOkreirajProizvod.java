/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpProizvod;

import java.util.ArrayList;
import model.Adresa;
import model.OpstiDomenskiObjekat;
import model.Proizvod;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOkreirajProizvod extends OpsteIzvrsenjeSO{
    Proizvod napravljen;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Proizvod a = (Proizvod) odo;
        
        boolean kr = bbp.kreirajSlog(a);
        ArrayList<OpstiDomenskiObjekat> listaProizvoda = bbp.vratiSve(a);
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : listaProizvoda) {
            Proizvod k = (Proizvod) opstiDomenskiObjekat;
            if((k.getNaziv() == null ? a.getNaziv()== null : k.getNaziv().equals(a.getNaziv())) ){
                napravljen = k;
                
                return true;
            }
        }
        
        return kr;
    }

    public Proizvod getNapravljen() {
        return napravljen;
    }
    
    
}
