/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpProizvod;

import java.util.ArrayList;
import model.OpstiDomenskiObjekat;
import model.Prodavac;
import model.Proizvod;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOpretraziProizvod extends OpsteIzvrsenjeSO{
    Proizvod nadjeni;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Proizvod p = (Proizvod) odo;
        ArrayList<OpstiDomenskiObjekat> listaProizvoda = bbp.vratiSve(p);
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : listaProizvoda) {
            Proizvod pr = (Proizvod) opstiDomenskiObjekat;
            if((pr.getNaziv() == null ? p.getNaziv()== null : pr.getNaziv().equals(p.getNaziv()))){
                nadjeni = pr;
                
                return true;
            }
        }
        return true;
    }

    public Proizvod getNadjeni() {
        return nadjeni;
    }
    
    }
    

