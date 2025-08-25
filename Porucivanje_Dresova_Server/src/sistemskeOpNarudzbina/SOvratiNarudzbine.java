/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpNarudzbina;

import java.util.ArrayList;
import model.Kupac;
import model.Narudzbina;
import model.OpstiDomenskiObjekat;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOvratiNarudzbine extends OpsteIzvrsenjeSO{
    private ArrayList<OpstiDomenskiObjekat> lista;
    private ArrayList<Narudzbina> listaNarudzbina;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Narudzbina n = (Narudzbina) odo;
        lista = bbp.vratiSve(odo);
        return true;
    }

    public ArrayList<Narudzbina> getListaNarudzbina() {
        listaNarudzbina = new ArrayList<>();
         for (OpstiDomenskiObjekat opstiDomenskiObjekat : lista) {
            listaNarudzbina.add((Narudzbina) opstiDomenskiObjekat);
        }
        
        return listaNarudzbina;
    }
    
    
}
