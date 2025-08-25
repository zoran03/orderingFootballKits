/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunik;

import forme.GlavnaFormaKupac;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.net.Socket;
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
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Zoki
 */
public class Komunikacija {
    private Socket s;
    private static Komunikacija instance;
    private Kupac k;
    private Prodavac p;
    GlavnaFormaKupac gfk;
    private Adresa a;
    private Proizvod pr;
    private Narudzbina n;
    private ArrayList<StavkaNarudzbine> listaStavki;

    public ArrayList<StavkaNarudzbine> getListaStavki() {
        return listaStavki;
    }

    public void setListaStavki(ArrayList<StavkaNarudzbine> listaStavki) {
        this.listaStavki = listaStavki;
    }
    

    public Narudzbina getN() {
        return n;
    }

    public void setN(Narudzbina n) {
        this.n = n;
    }
    
    
    
    public Proizvod getPr() {
        return pr;
    }

    public void setPr(Proizvod pr) {
        this.pr = pr;
    }
    
    
    public Adresa getA() {
        return a;
    }

    public void setA(Adresa a) {
        this.a = a;
    }
    

    public GlavnaFormaKupac getGfk() {
        return gfk;
    }

    public void setGfk(GlavnaFormaKupac gfk) {
        this.gfk = gfk;
    }
    

    public Prodavac getP() {
        return p;
    }

    public void setP(Prodavac p) {
        this.p = p;
    }
    

    public Kupac getK() {
        return k;
    }

    public void setK(Kupac k) {
        this.k = k;
    }

    
    public Socket getS() {
        return s;
    }

    public void setS(Socket s) {
        this.s = s;
    }
    
    private Komunikacija(){
        try {
            s = new Socket("localhost",9000);
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public static Komunikacija getInstance(){
        if(instance == null){
            instance = new Komunikacija();
        }
        return instance;
    }
    public ServerskiOdgovor primiOdgovor(){
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return (ServerskiOdgovor) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
        
    }
    public void posaljiZahtev(KlijentskiZahtev kz){
        try { 
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(kz);
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
}
