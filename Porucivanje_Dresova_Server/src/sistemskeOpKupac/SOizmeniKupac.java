/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpKupac;

import model.Kupac;
import model.OpstiDomenskiObjekat;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOizmeniKupac extends OpsteIzvrsenjeSO{

    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        if(odo instanceof Kupac kupac){
            if(kupac.getIme() == null || kupac.getPrezime() == null || kupac.getBrTelefona() == null){
                return false;
            }
            if(!(kupac.getBrTelefona().startsWith("0"))){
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
        Kupac izmenjeni = (Kupac) odo;
        boolean izmena = bbp.azurirajSlog2(izmenjeni);
        return izmena;
    }
    
}
