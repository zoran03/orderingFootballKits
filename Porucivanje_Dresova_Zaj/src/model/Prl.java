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
public class Prl implements Serializable{
    private Prodavac idProdavac;
    private Lokal idLokal;
    private String smena;

    public Prl() {
    }

    public Prl(Prodavac idProdavac, Lokal idLokal, String smena) {
        this.idProdavac = idProdavac;
        this.idLokal = idLokal;
        this.smena = smena;
    }

    public Prodavac getIdProdavac() {
        return idProdavac;
    }

    public void setIdProdavac(Prodavac idProdavac) {
        this.idProdavac = idProdavac;
    }

    public Lokal getIdLokal() {
        return idLokal;
    }

    public void setIdLokal(Lokal idLokal) {
        this.idLokal = idLokal;
    }

    public String getSmena() {
        return smena;
    }

    public void setSmena(String smena) {
        this.smena = smena;
    }

    @Override
    public String toString() {
        return "Prl{" + "idProdavac=" + idProdavac + ", idLokal=" + idLokal + ", smena=" + smena + '}';
    }
    
}
