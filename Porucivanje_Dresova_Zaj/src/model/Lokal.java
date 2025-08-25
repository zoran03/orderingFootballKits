/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Zoki
 */
public class Lokal implements Serializable{
    private int idLokal;
    private String naziv;
    private String adresa;

    public Lokal() {
    }

    public Lokal(int idLokal, String naziv, String adresa) {
        this.idLokal = idLokal;
        this.naziv = naziv;
        this.adresa = adresa;
    }

    public int getIdLokal() {
        return idLokal;
    }

    public void setIdLokal(int idLokal) {
        this.idLokal = idLokal;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    @Override
    public String toString() {
        return "Lokal{" + "idLokal=" + idLokal + ", naziv=" + naziv + ", adresa=" + adresa + '}';
    }
    
   
}
