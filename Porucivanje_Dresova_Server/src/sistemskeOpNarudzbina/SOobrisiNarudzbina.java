/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpNarudzbina;

import model.Narudzbina;
import model.OpstiDomenskiObjekat;
import model.StavkaNarudzbine;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOobrisiNarudzbina extends OpsteIzvrsenjeSO{
    StavkaNarudzbine s = new StavkaNarudzbine();
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Narudzbina n = (Narudzbina) odo;
        s.setIdNarudzbina(n);
        
        boolean brisi2 = bbp.obrisiSlog(s);
        boolean brisi = bbp.obrisiSlog(n);
        return brisi;
        
        
    }
    
}
