/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpNarudzbina;

import model.Kupac;
import model.OpstiDomenskiObjekat;
import model.StavkaNarudzbine;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOkreirajStavku extends OpsteIzvrsenjeSO{

    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        StavkaNarudzbine nova = (StavkaNarudzbine) odo;
        boolean novi = bbp.kreirajSlog(nova);
        return novi;
    }
    
}
