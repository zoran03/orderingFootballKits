/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpProdavac;


import model.Kupac;
import model.OpstiDomenskiObjekat;
import model.Prodavac;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOkreirajProdavac extends OpsteIzvrsenjeSO{

    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        if(odo instanceof Prodavac prodavac){
            if(prodavac.getIme() == null || prodavac.getPrezime() == null || prodavac.getBrTelefona() == null){
                return false;
            }
            if(!(prodavac.getBrTelefona().startsWith("0"))){
                return false;
            }
            
        }
        else{
            return false;
        }
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Prodavac noviProdavac = (Prodavac) odo;
        boolean novi = bbp.kreirajSlog(noviProdavac);
        return novi;
    }
    
}
