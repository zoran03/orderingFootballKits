/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author Zoki
 */
public class Proizvod implements OpstiDomenskiObjekat{
    private int idProizvod;
    private String naziv;
    private double cena;
    //private List<String> velicina;
    private String velicina;
    private int dostupnaKolicina;

    public Proizvod() {
    }

    public Proizvod(int idProizvod, String naziv, double cena, String velicina, int dostupnaKolicina) {
        this.idProizvod = idProizvod;
        this.naziv = naziv;
        this.cena = cena;
        //List<String> velicina1 = Arrays.stream(velicina.split(",")).map(String::trim).collect(Collectors.toList());
        this.velicina = velicina;
        this.dostupnaKolicina = dostupnaKolicina;
    }

    public int getIdProizvod() {
        return idProizvod;
    }

    public void setIdProizvod(int idProizvod) {
        this.idProizvod = idProizvod;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public String getVelicina() {
        return velicina;
    }

    public void setVelicina(String velicina) {
        this.velicina = velicina;
    }

    public int getDostupnaKolicina() {
        return dostupnaKolicina;
    }

    public void setDostupnaKolicina(int dostupnaKolicina) {
        this.dostupnaKolicina = dostupnaKolicina;
    }
    

    @Override
    public String toString() {
        return "Proizvod{" + "idProizvod=" + idProizvod + ", naziv=" + naziv + ", cena=" + cena + ", velicina=" + velicina + '}';
    }

    @Override
    public String vrednostAtr() {
        return "'"+naziv + "','" + cena + "','" + velicina + "','" + dostupnaKolicina + "'";
    }

    @Override
    public String promeniVrednostAtr() {
        return "naziv='" + naziv + "', " +
           "cena='" + cena + "', " +
           "velicina='" + velicina + "', " +
           "dostupnaKolicina='" + dostupnaKolicina + "'";
    }

    @Override
    public String vratiNazivTabele() {
        return "proizvod";
    }

    @Override
    public String vratiWhereUslov() {
        return "";
    }

    @Override
    public String vratiNazivPoKoloni(int column) {
        String[] kolone = {"idProizvod","naziv","cena","velicina","dostupnaKolicina"};
        return kolone[column];
    }

    @Override
    public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idProizvod='"+idProizvod+"'";
    }

    @Override
    public String vratiNaziveKolona() {
        return "naziv,cena,velicina,dostupnaKolicina";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();

    while (rs.next()) {
        Proizvod p = new Proizvod();
        p.setIdProizvod(rs.getInt("idProizvod"));
        p.setNaziv(rs.getString("naziv"));
        p.setCena(rs.getDouble("cena"));
        p.setVelicina(rs.getString("velicina"));
        p.setDostupnaKolicina(rs.getInt("dostupnaKolicina"));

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
        return "pr";
    }
    
}
