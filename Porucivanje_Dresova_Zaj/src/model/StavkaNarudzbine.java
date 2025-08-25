/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Zoki
 */
public class StavkaNarudzbine implements OpstiDomenskiObjekat{
    private int rb;
    private Narudzbina idNarudzbina;
    private String velicina;
    private double iznos;
    private int narucenaKolicina;
    
    private Proizvod idProizvod;

    public StavkaNarudzbine() {
    }

    public StavkaNarudzbine(int rb, String velicina, double iznos, Narudzbina idNarudzbina, Proizvod idProizvod, int narucenaKolicina) {
        this.rb = rb;
        
        this.velicina = velicina;
        this.iznos = iznos;
        this.idNarudzbina = idNarudzbina;
        
        this.idProizvod = idProizvod;
        this.narucenaKolicina = narucenaKolicina;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public Narudzbina getIdNarudzbina() {
        return idNarudzbina;
    }

    public void setIdNarudzbina(Narudzbina idNarudzbina) {
        this.idNarudzbina = idNarudzbina;
    }

    public String getVelicina() {
        return velicina;
    }

    public void setVelicina(String velicina) {
        this.velicina = velicina;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public int getNarucenaKolicina() {
        return narucenaKolicina;
    }

    public void setNarucenaKolicina(int narucenaKolicina) {
        this.narucenaKolicina = narucenaKolicina;
    }

    

    public Proizvod getIdProizvod() {
        return idProizvod;
    }

    public void setIdProizvod(Proizvod idProizvod) {
        this.idProizvod = idProizvod;
    }

    @Override
    public String vrednostAtr() {
        return "'"+velicina + "','" + iznos + "','" + idNarudzbina.getIdNarudzbina() + "','" + idProizvod.getIdProizvod() + "','" + narucenaKolicina + "'";
    }

    @Override
    public String promeniVrednostAtr() {
        return "velicina='" + velicina + "', " +
           "iznos='" + iznos + "', " +
           "idNarudzbina='" + idNarudzbina.getIdNarudzbina() + "', " +
           "idProizvod='" + idProizvod.getIdProizvod() + "', "+"narucenaKolicina='"+narucenaKolicina+"'";
    }

    @Override
    public String vratiNazivTabele() {
        return "stavka_narudzbinee";
    }

    @Override
    public String vratiWhereUslov() {
        return "idNarudzbina='" + idNarudzbina.getIdNarudzbina() + "'";
    }

    @Override
    public String vratiNazivPoKoloni(int column) {
        String[] kolone = {"rb","velicina","iznos","idNarudzbina","idProizvod","narucenaKolicina"};
        return kolone[column];
    }

    @Override
    public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException {
        int rb = rs.getInt("rb");
        String velicina = rs.getString("velicina");
        double iznos = rs.getDouble("iznos");
        int idNarudzbina = rs.getInt("idNarudzbina");
        int idProizvod = rs.getInt("idProizvod");
        int narucenaKol = rs.getInt("narucenaKolicina");
        Narudzbina n = new Narudzbina();
        n.setIdNarudzbina(idNarudzbina);
        Proizvod k = new Proizvod();
        k.setIdProizvod(idProizvod);
        StavkaNarudzbine s = new StavkaNarudzbine(rb, velicina, iznos, n, k, narucenaKol);
        return s;
        
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "rb='"+rb+"'";
    }

    @Override
    public String vratiNaziveKolona() {
        return "velicina,iznos,idNarudzbina,idProizvod,narucenaKolicina";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int rb = rs.getInt("rb");
            String velicina = rs.getString("velicina");
            double iznos = rs.getDouble("iznos");
            int idNarudzbina = rs.getInt("idNarudzbina");
            int idProizvod = rs.getInt("idProizvod");
            int narucenaKol = rs.getInt("narucenaKolicina");
            String naziv = rs.getString("naziv");
            Narudzbina n = new Narudzbina();
            n.setIdNarudzbina(idNarudzbina);
            Proizvod k = new Proizvod();
            k.setIdProizvod(idProizvod);
            k.setNaziv(naziv);
            StavkaNarudzbine s = new StavkaNarudzbine(rb, velicina, iznos, n, k, narucenaKol);
            lista.add(s);
            
        }
        System.out.println("DAJ NE SPRDAJ TE ME VISE:  "+lista);
        return lista;
    }

    @Override
    public String join() {
        return "JOIN Proizvod pr ON s.idProizvod = pr.idProizvod";
    }

    @Override
    public String alias() {
        return "s";
    }
    
}
