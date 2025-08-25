/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package kontroler;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Adresa;
import model.Kupac;
import model.Narudzbina;
import model.Prodavac;
import model.Proizvod;
import model.StavkaNarudzbine;
import sistemskeOpAdresa.SOizmeniAdresa;
import sistemskeOpAdresa.SOkreirajAdresa;
import sistemskeOpAdresa.SOobrisiAdresa;
import sistemskeOpAdresa.SOvratiAdresuPoID;
import sistemskeOpKupac.SOizmeniKupac;
import sistemskeOpKupac.SOprijaviKupac;
import sistemskeOpKupac.SOkreirajKupac;
import sistemskeOpKupac.SOobrisiKupac;
import sistemskeOpKupac.SOvratiKupce;
import sistemskeOpNarudzbina.SOizmeniNarudzbina;
import sistemskeOpNarudzbina.SOkreirajNarudzbina;
import sistemskeOpNarudzbina.SOkreirajStavku;
import sistemskeOpNarudzbina.SOobrisiNarudzbina;
import sistemskeOpNarudzbina.SOvratiNarudzbine;
import sistemskeOpProdavac.SOkreirajProdavac;
import sistemskeOpProdavac.SOobrisiProdavac;
import sistemskeOpProdavac.SOprijaviProdavac;
import sistemskeOpProdavac.SOvratiProdavce;
import sistemskeOpProizvod.SOkreirajProizvod;
import sistemskeOpProizvod.SOpretraziProizvod;
import sistemskeOpProizvod.SOvratiProizvode;
import sistemskeOpStavka.SOvratiStavke;


/**
 *
 * @author USER
 */
public class Kontroler {

    private static Kontroler instance;
    

    private Kontroler() {
        
    }

    public static Kontroler getInstance() {
        if (instance == null) {
            instance = new Kontroler();
        }
        return instance;
    }

    public Kupac login(Kupac k) throws SQLException {
        SOprijaviKupac prijavi = new SOprijaviKupac();
        prijavi.opsteIzvrsenjeSO(k);
        return prijavi.getUlKupac();
    }

    public boolean registracija(Kupac kupac) throws SQLException {
        SOkreirajKupac so = new SOkreirajKupac();
        return so.opsteIzvrsenjeSO(kupac);
    }

    public boolean obrisiNalog(Kupac kupac) throws SQLException {
        SOobrisiKupac so = new SOobrisiKupac();
        return so.opsteIzvrsenjeSO(kupac);
    }

    public boolean izmeniNalog(Kupac kupac) throws SQLException {
        SOizmeniKupac so = new SOizmeniKupac();
        return so.opsteIzvrsenjeSO(kupac);
    }

    public Prodavac login2(Prodavac prodavac) throws SQLException {
        SOprijaviProdavac so = new SOprijaviProdavac();
        so.opsteIzvrsenjeSO(prodavac);
        return so.getUlogovani();
    }

    public boolean registracija2(Prodavac prodavac) throws SQLException {
        SOkreirajProdavac so = new SOkreirajProdavac();
        return so.opsteIzvrsenjeSO(prodavac);
    }

    public boolean obrisiNalog2(Prodavac prodavac) throws SQLException {
        SOobrisiProdavac so = new SOobrisiProdavac();
        return so.opsteIzvrsenjeSO(prodavac);
    }

    public List<Proizvod> vratiListuP(Proizvod param) throws SQLException {
        SOvratiProizvode so = new SOvratiProizvode();
        so.opsteIzvrsenjeSO(param);
        return so.getListaProizvoda();
    }

    public Proizvod pretraziProizvod(Proizvod proizvod) throws SQLException {
        SOpretraziProizvod so = new SOpretraziProizvod();
        so.opsteIzvrsenjeSO(proizvod);
        return so.getNadjeni();
    }

    public Adresa kreirajAdresu(Adresa adresa) throws SQLException {
        SOkreirajAdresa so = new SOkreirajAdresa();
        so.opsteIzvrsenjeSO(adresa);
        return so.getUlogovana();
    }

    public boolean izmeniAdresu(Adresa adresa) throws SQLException {
        SOizmeniAdresa so = new SOizmeniAdresa();
        return so.opsteIzvrsenjeSO(adresa);
    }

    public Adresa vratiAdresuPoId(Adresa adresa) throws SQLException {
        SOvratiAdresuPoID so = new SOvratiAdresuPoID();
        so.opsteIzvrsenjeSO(adresa);
        return so.getUlogovana();
    }

    public boolean obrisiAdresu(Adresa adresa) throws SQLException {
        SOobrisiAdresa so = new SOobrisiAdresa();
        return so.opsteIzvrsenjeSO(adresa);
    }

    public Proizvod kreirajProizvod(Proizvod proizvod) throws SQLException {
        SOkreirajProizvod so = new SOkreirajProizvod();
        so.opsteIzvrsenjeSO(proizvod);
        return so.getNapravljen();
    }

    public List<Kupac> vratListuK(Kupac kupac) throws SQLException {
        SOvratiKupce so = new SOvratiKupce();
        so.opsteIzvrsenjeSO(kupac);
        return so.getListaKupaca();
    }

    public List<Prodavac> vratiProdavce(Prodavac prodavac) throws SQLException {
        SOvratiProdavce so = new SOvratiProdavce();
        so.opsteIzvrsenjeSO(prodavac);
        return so.getListaProdavaca();
    }

    public Narudzbina kreirajNarudzbinu(Narudzbina narudzbina) throws SQLException {
        SOkreirajNarudzbina so = new SOkreirajNarudzbina();
        so.opsteIzvrsenjeSO(narudzbina);
        return so.getNapravljena();
    }

    public boolean kreirajStavku(StavkaNarudzbine stavkaNarudzbine) throws SQLException {
        SOkreirajStavku so = new SOkreirajStavku();
        return so.opsteIzvrsenjeSO(stavkaNarudzbine);
    }

    public boolean izmeniNarudzbinu(Narudzbina narudzbina) throws SQLException {
        SOizmeniNarudzbina so = new SOizmeniNarudzbina();
        return so.opsteIzvrsenjeSO(narudzbina);
    }

    public List<Narudzbina> vratiNarudzbine(Narudzbina narudzbina) throws SQLException {
        SOvratiNarudzbine so = new SOvratiNarudzbine();
        so.opsteIzvrsenjeSO(narudzbina);
        return so.getListaNarudzbina();
    }

    public List<StavkaNarudzbine> vratiStavke(StavkaNarudzbine stavkaNarudzbine) throws SQLException {
        SOvratiStavke so = new SOvratiStavke();
        so.opsteIzvrsenjeSO(stavkaNarudzbine);
        return so.getListaNarudzbina();
        
    }

    public boolean obrisiNarudzbinu(Narudzbina narudzbina) throws SQLException {
        SOobrisiNarudzbina so = new SOobrisiNarudzbina();
        return so.opsteIzvrsenjeSO(narudzbina);
    }

   

    

    

}
