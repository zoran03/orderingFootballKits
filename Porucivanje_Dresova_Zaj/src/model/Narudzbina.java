/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Zoki
 */
public class Narudzbina implements OpstiDomenskiObjekat{
    private int idNarudzbina;
    private Date datumNarudzbine;
    private double ukupanIznos;
    private Prodavac idProdavac;
    private Kupac idKupac;
    private ArrayList<StavkaNarudzbine> listaStavki;

    public Narudzbina() {
    }

    public Narudzbina(int idNarudzbina, Date datumNarudzbine, double ukupanIznos, Prodavac idProdavac, Kupac idKupac, ArrayList<StavkaNarudzbine> listaStavki) {
        this.idNarudzbina = idNarudzbina;
        this.datumNarudzbine = datumNarudzbine;
        this.ukupanIznos = ukupanIznos;
        this.idProdavac = idProdavac;
        this.idKupac = idKupac;
        this.listaStavki = listaStavki;
    }

    public ArrayList<StavkaNarudzbine> getListaStavki() {
        return listaStavki;
    }

    public void setListaStavki(ArrayList<StavkaNarudzbine> listaStavki) {
        this.listaStavki = listaStavki;
    }
    

    public int getIdNarudzbina() {
        return idNarudzbina;
    }

    public void setIdNarudzbina(int idNarudzbina) {
        this.idNarudzbina = idNarudzbina;
    }

    public Date getDatumNarudzbine() {
        return datumNarudzbine;
    }

    public void setDatumNarudzbine(Date datumNarudzbine) {
        this.datumNarudzbine = datumNarudzbine;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Prodavac getIdProdavac() {
        return idProdavac;
    }

    public void setIdProdavac(Prodavac idProdavac) {
        this.idProdavac = idProdavac;
    }

    public Kupac getIdKupac() {
        return idKupac;
    }

    public void setIdKupac(Kupac idKupac) {
        this.idKupac = idKupac;
    }

    @Override
    public String vrednostAtr() {
        java.util.Date utilDate = datumNarudzbine;
        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
        return "'"+sqlDate + "','" + ukupanIznos + "','" + idProdavac.getIdProdavac() + "','" + idKupac.getIdKupac() + "'";
    }

    @Override
    public String promeniVrednostAtr() {
        java.util.Date utilDate = datumNarudzbine;
        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime()); 
        return "datumNarudzbine='" + sqlDate + "', " +
           "ukupanIznos='" + ukupanIznos + "', " +
           "idProdavac='" + idProdavac.getIdProdavac() + "', " +
           "idKupac='" + idKupac.getIdKupac() + "'" ;
    }

    @Override
    public String vratiNazivTabele() {
        return "narudzbinaa";
    }

    @Override
    public String vratiWhereUslov() {
        return "idNarudzbina='"+idNarudzbina+"'";
    }

    @Override
    public String vratiNazivPoKoloni(int column) {
        String[] kolone = {"idNarudzbina","datumNarudzbine","ukupanIznos","idProdavac","idKupac"};
        return kolone[column];
    }

    @Override
    public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException {
        int id = rs.getInt("idNarudzbina");
        java.sql.Date sqlD = rs.getDate("datumNarudzbine");
        java.util.Date datum = new java.util.Date(sqlD.getTime());
        double ukupanIznos = rs.getDouble("ukupanIznos");
        int idProdavac = rs.getInt("idProdavac");
        int idKupac = rs.getInt("idKupac");
        Prodavac p = new Prodavac();
        p.setIdProdavac(idProdavac);
        Kupac k = new Kupac();
        k.setIdKupac(idKupac);
        Narudzbina n = new Narudzbina(id, datum, ukupanIznos, p, k, null);
        return n;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idNarudzbina='"+idNarudzbina+"'";
    }

    @Override
    public String vratiNaziveKolona() {
        return "datumNarudzbine,ukupanIznos,idProdavac,idKupac";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int id = rs.getInt("idNarudzbina");
            java.sql.Date sqlD = rs.getDate("datumNarudzbine");
            java.util.Date datum = new java.util.Date(sqlD.getTime());
            double ukupanIznos = rs.getDouble("ukupanIznos");
            int idProdavac = rs.getInt("idProdavac");
            int idKupac = rs.getInt("idKupac");
            String imeKupca = rs.getString("ime");
            Prodavac p = new Prodavac();
            p.setIdProdavac(idProdavac);
            Kupac k = new Kupac();
            k.setIdKupac(idKupac);
            k.setIme(imeKupca);
            Narudzbina n = new Narudzbina(id, datum, ukupanIznos, p, k, null);
            lista.add(n);
        }
        return lista;
    }

    @Override
    public String join() {
        return "JOIN Kupac k ON n.idKupac = k.idKupac";
    }

    @Override
    public String alias() {
        return "n";
    }
    
    
}
