/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpProdavac;

import java.util.ArrayList;

import model.OpstiDomenskiObjekat;
import model.Prodavac;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOprijaviProdavac extends OpsteIzvrsenjeSO{
    Prodavac ulogovani;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Prodavac login = (Prodavac) odo;
        ArrayList<OpstiDomenskiObjekat> listaProdavaca = bbp.vratiSve(login);
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : listaProdavaca) {
            Prodavac p = (Prodavac) opstiDomenskiObjekat;
            if((p.getKorisnickoIme() == null ? login.getKorisnickoIme() == null : p.getKorisnickoIme().equals(login.getKorisnickoIme())) && (p.getSifra()== null ? login.getSifra()== null : p.getSifra().equals(login.getSifra()))){
                ulogovani = p;
                
                return true;
            }
        }
        return true;
    }

    public Prodavac getUlogovani() {
        return ulogovani;
    }
    
}
