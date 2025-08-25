/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Adresa;
import model.Kupac;
import model.Narudzbina;
import model.OpstiDomenskiObjekat;
import model.Prodavac;
import model.Proizvod;
import model.StavkaNarudzbine;

import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Zoki
 */
public class ObradaKlijenta extends Thread {
    private Socket s;

    public ObradaKlijenta(Socket s) {
        this.s = s;
    }
    
    @Override
    public void run() {
        
        while(true){    
        KlijentskiZahtev kz = primiZahtev();
        ServerskiOdgovor so = new ServerskiOdgovor();
        switch (kz.getOperacija()) {
            case Operacije.Operacije.LOGIN:
            {
                try {
                    Kupac k = kontroler.Kontroler.getInstance().login((Kupac)kz.getParam());
                    so.setOdgovor(k);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.REGISTRACIJA:
            {
                try {
                    boolean uspesnaReg = kontroler.Kontroler.getInstance().registracija((Kupac)kz.getParam());
                    so.setOdgovor(uspesnaReg);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.OBRISI_NALOG:
            {
                try {
                    boolean uspehBrisanja = kontroler.Kontroler.getInstance().obrisiNalog((Kupac)kz.getParam());
                    so.setOdgovor(uspehBrisanja);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.IZMENI_NALOG:
            {
                try {
                    boolean uspehIzmene = kontroler.Kontroler.getInstance().izmeniNalog((Kupac)kz.getParam());
                    so.setOdgovor(uspehIzmene);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.LOGIN2:
            {
                try {
                    Prodavac p = kontroler.Kontroler.getInstance().login2((Prodavac)kz.getParam());
                    so.setOdgovor(p);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.REGISTRACIJA2:
            {
                try {
                    boolean uspesnaReg2 = kontroler.Kontroler.getInstance().registracija2((Prodavac)kz.getParam());
                    so.setOdgovor(uspesnaReg2);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.OBRISI_NALOG2:
            {
                try {
                    boolean uspehBrisanja2 = kontroler.Kontroler.getInstance().obrisiNalog2((Prodavac)kz.getParam());
                    so.setOdgovor(uspehBrisanja2);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.VRATI_PROIZVODE:
            {
                try {
                    List<Proizvod> listaP = kontroler.Kontroler.getInstance().vratiListuP((Proizvod)kz.getParam());
                    so.setOdgovor(listaP);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.PRETRAZI_PROIZVOD:
            {
                try {
                    Proizvod p = kontroler.Kontroler.getInstance().pretraziProizvod((Proizvod)kz.getParam());
                    so.setOdgovor(p);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.KREIRAJ_ADRESA:
            {
                try {
                    Adresa uspesnaAdr = kontroler.Kontroler.getInstance().kreirajAdresu((Adresa)kz.getParam());
                    so.setOdgovor(uspesnaAdr);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.IZMENI_ADRESA:
            {
                try {
                    boolean uspehAdrese = kontroler.Kontroler.getInstance().izmeniAdresu((Adresa)kz.getParam());
                    so.setOdgovor(uspehAdrese);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.VRATI_ADRESU_PO_ID:
            {
                try {
                    Adresa a = kontroler.Kontroler.getInstance().vratiAdresuPoId((Adresa)kz.getParam());
                    so.setOdgovor(a);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.OBRISI_ADRESA:
            {
                try {
                    boolean obrisi = kontroler.Kontroler.getInstance().obrisiAdresu((Adresa)kz.getParam());
                    so.setOdgovor(obrisi);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.KREIRAJ_PROIZVOD:
            {
                try {
                    Proizvod uspesanPr = kontroler.Kontroler.getInstance().kreirajProizvod((Proizvod)kz.getParam());
                    so.setOdgovor(uspesanPr);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.VRATI_KUPCE:
            {
                try {
                    List<Kupac> listaKupaca = kontroler.Kontroler.getInstance().vratListuK((Kupac)kz.getParam());
                    so.setOdgovor(listaKupaca);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.VRATI_PRODAVCE:
            {
                try {
                    List<Prodavac> listProdavaca = kontroler.Kontroler.getInstance().vratiProdavce((Prodavac)kz.getParam());
                    so.setOdgovor(listProdavaca);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
            }
            case Operacije.Operacije.KREIRAJ_NARUDZBINU:
            {
                try {
                    Narudzbina n = kontroler.Kontroler.getInstance().kreirajNarudzbinu((Narudzbina)kz.getParam());
                    so.setOdgovor(n);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.KREIRAJ_STAVKU:
            {
                try {
                    boolean uspesna = kontroler.Kontroler.getInstance().kreirajStavku((StavkaNarudzbine)kz.getParam());
                    so.setOdgovor(uspesna);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.IZMENI_NARUDZBINA:
            {
                try {
                    boolean uspehIzmene = kontroler.Kontroler.getInstance().izmeniNarudzbinu((Narudzbina)kz.getParam());
                    so.setOdgovor(uspehIzmene);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.VRATI_NARUDZBINE:
            {
                try {
                    List<Narudzbina> narudzbine = kontroler.Kontroler.getInstance().vratiNarudzbine((Narudzbina)kz.getParam());
                    so.setOdgovor(narudzbine);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.VRATI_STAVKE:
            {
                try {
                    List<StavkaNarudzbine> stavke = kontroler.Kontroler.getInstance().vratiStavke((StavkaNarudzbine)kz.getParam());
                    so.setOdgovor(stavke);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;
            case Operacije.Operacije.OBRISI_NARUDZBINU:
            {
                try {
                    boolean obrisii = kontroler.Kontroler.getInstance().obrisiNarudzbinu((Narudzbina)kz.getParam());
                    so.setOdgovor(obrisii);
                } catch (SQLException ex) {
                    Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
                break;


                        


                
                        



                        
















            default:
                
                System.out.println("Greska");
        }
        
        posaljiOdgovor(so);}
        
    }

    private KlijentskiZahtev primiZahtev(){
         
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            try {
                return (KlijentskiZahtev) ois.readObject();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
        
        
    }

    private void posaljiOdgovor(ServerskiOdgovor so) {
        try { 
            ObjectOutputStream ous = new ObjectOutputStream(s.getOutputStream());
            ous.writeObject(so);
            ous.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijenta.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
