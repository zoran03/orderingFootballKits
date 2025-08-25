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
public class Prodavac implements OpstiDomenskiObjekat{
    private int idProdavac;
    private String ime;
    private String prezime;
    private String brTelefona;
    private String korisnickoIme;
    private String sifra;

    public Prodavac() {
    }

    public Prodavac(int idProdavac, String ime, String prezime, String brTelefona, String korisnickoIme, String sifra) {
        this.idProdavac = idProdavac;
        this.ime = ime;
        this.prezime = prezime;
        this.brTelefona = brTelefona;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
    }

    public int getIdProdavac() {
        return idProdavac;
    }

    public void setIdProdavac(int idProdavac) {
        this.idProdavac = idProdavac;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getBrTelefona() {
        return brTelefona;
    }

    public void setBrTelefona(String brTelefona) {
        this.brTelefona = brTelefona;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public String vrednostAtr() {
        return "'"+ime + "','" + prezime + "','" + brTelefona + "','" + korisnickoIme + "','" + sifra + "'";
    }

    @Override
    public String promeniVrednostAtr() {
         return "ime='" + ime + "', " +
           "prezime='" + prezime + "', " +
           "brTelefona='" + brTelefona + "', " +
           "korisnickoIme='" + korisnickoIme + "', " +
           "sifra='" + sifra + "'";
    }

    @Override
    public String vratiNazivTabele() {
        return "prodavac";
    }

    @Override
    public String vratiWhereUslov() {
        return "korisnickoIme = '" + korisnickoIme + "' AND sifra = '" + sifra + "'";
    }

    @Override
    public String vratiNazivPoKoloni(int column) {
        String[] kolone = {"idProdavac","ime","prezime","brTelefona","korisnickoIme","sifra"};
        return kolone[column];
    }

    @Override
    public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException {
        int id = rs.getInt("idProdavac");
        String ime = rs.getString("ime");
        String prezime = rs.getString("prezime");
        String brTelefona = rs.getString("brTelefona");
        String korisnickoIme = rs.getString("korisnickoIme");
        String sifra = rs.getString("sifra");
        return new Prodavac(id, ime, prezime, brTelefona, korisnickoIme, sifra);
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idProdavac='"+idProdavac+"'";
    }

    @Override
    public String vratiNaziveKolona() {
        return "ime,prezime,brTelefona,korisnickoIme,sifra";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int id = rs.getInt("idProdavac");
            String ime = rs.getString("ime");
            String prezime = rs.getString("prezime");
            String brTelefona = rs.getString("brTelefona");
            String korisnickoIme = rs.getString("korisnickoIme");
            String sifra = rs.getString("sifra");
            Prodavac p = new Prodavac(id, ime, prezime, brTelefona, korisnickoIme, sifra);
            lista.add(p);
        }
        return lista;
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alias() {
        return "p";
    }
    
    
}
