/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOpKupac;

import java.util.ArrayList;
import model.Kupac;
import model.OpstiDomenskiObjekat;
import sistemskeOp.OpsteIzvrsenjeSO;

/**
 *
 * @author Zoki
 */
public class SOprijaviKupac extends OpsteIzvrsenjeSO{
    Kupac ulogovaniKupac;
    @Override
    public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception {
        return true;
    }

    @Override
    public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception {
        Kupac login = (Kupac) odo;
        ArrayList<OpstiDomenskiObjekat> listaKupaca = bbp.vratiSve(login);
        
        for (OpstiDomenskiObjekat opstiDomenskiObjekat : listaKupaca) {
            Kupac k = (Kupac) opstiDomenskiObjekat;
            if((k.getKorisnickoIme() == null ? login.getKorisnickoIme() == null : k.getKorisnickoIme().equals(login.getKorisnickoIme())) && (k.getSifra()== null ? login.getSifra()== null : k.getSifra().equals(login.getSifra()))){
                ulogovaniKupac = k;
                ulogovaniKupac.setStatus("online");
                boolean bravo = bbp.azurirajSlog(ulogovaniKupac);
                System.out.println("INDEX ULOGOVANOG KUPCA JE  "+ulogovaniKupac.getIdKupac());
                return bravo;
            }
        }
        return true;
    }
    public Kupac getUlKupac(){
        return ulogovaniKupac;
    }
}
