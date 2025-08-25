/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Zoki
 */
public class Kupac implements OpstiDomenskiObjekat{
    private int idKupac;
    private String ime;
    private String prezime;
    private String brTelefona;
    private String korisnickoIme;
    private String sifra;
    private NacinPlacanja idNacinPlacanja;
    private String status;
    private Adresa idAdresa;

    public Kupac() {
    }

    public Kupac(int idKupac, String ime, String prezime, String brTelefona, String korisnickoIme, String sifra,  Adresa idAdresa, String status) {
        this.idKupac = idKupac;
        this.ime = ime;
        this.prezime = prezime;
        this.brTelefona = brTelefona;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        
        this.idAdresa = idAdresa;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public Adresa getIdAdresa() {
        return idAdresa;
    }

    public void setIdAdresa(Adresa idAdresa) {
        this.idAdresa = idAdresa;
    }
    

    public int getIdKupac() {
        return idKupac;
    }

    public void setIdKupac(int idKupac) {
        this.idKupac = idKupac;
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

    public NacinPlacanja getIdNacinPlacanja() {
        return idNacinPlacanja;
    }

    public void setIdNacinPlacanja(NacinPlacanja idNacinPlacanja) {
        this.idNacinPlacanja = idNacinPlacanja;
    }

    @Override
    public String vrednostAtr() {
        return "'"+ime + "','" + prezime + "','" + brTelefona + "','" + korisnickoIme + "','" + sifra + "','" + idAdresa.getIdAdresa()+"','"+status+"'";
    }

    @Override
    public String promeniVrednostAtr() {
        return "ime='" + ime + "', " +
           "prezime='" + prezime + "', " +
           "brTelefona='" + brTelefona + "', " +
           "korisnickoIme='" + korisnickoIme + "', " +
           "sifra='" + sifra + "', " +
           "idAdresa='" + idAdresa.getIdAdresa()+"', "+"status='" + status + "'";
    }

    @Override
    public String vratiNazivTabele() {
        return "kupac";
    }

    @Override
    public String vratiWhereUslov() {
        return "korisnickoIme = '" + korisnickoIme + "' AND sifra = '" + sifra + "'";
    }

    @Override
    public String vratiNazivPoKoloni(int column) {
        String[] kolone = {"idKupac","ime","prezime","brTelefona","korisnickoIme","sifra","idAdresa","status"};
        return kolone[column];
    }

    @Override
    public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException {
        int id = rs.getInt("idKupac");
        String ime = rs.getString("ime");
        String prezime = rs.getString("prezime");
        String brTelefona = rs.getString("brTelefona");
        String korisnickoIme = rs.getString("korisnickoIme");
        String sifra = rs.getString("sifra");
        int idAdresa = rs.getInt("idAdresa");
        String status = rs.getString("status");

        Adresa a = new Adresa();
        a.setIdAdresa(idAdresa);

        return new Kupac(idKupac, ime, prezime, brTelefona, korisnickoIme, sifra, a, status);
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idKupac='"+idKupac+"'";
    }

    @Override
    public String vratiNaziveKolona() {
        return "ime,prezime,brTelefona,korisnickoIme,sifra,idAdresa,status";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int id = rs.getInt("idKupac");
        String ime = rs.getString("ime");
        String prezime = rs.getString("prezime");
        String brTelefona = rs.getString("brTelefona");
        String korisnickoIme = rs.getString("korisnickoIme");
        String sifra = rs.getString("sifra");
        int idAdresa = rs.getInt("idAdresa");
        Adresa a = new Adresa();
        a.setIdAdresa(idAdresa);
        String status = rs.getString("status");
        
        Kupac k = new Kupac(id, ime, prezime, brTelefona, korisnickoIme, sifra, a, status);
        lista.add(k);
        }
        return lista;
    }

    

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alias() {
        return "k";
    }

    
    
    
}
