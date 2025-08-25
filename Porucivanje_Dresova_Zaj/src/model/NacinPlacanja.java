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
public class NacinPlacanja implements Serializable{
    private int idNacinPlacanja;
    private String vrstaPlacanja;

    public NacinPlacanja() {
    }

    public NacinPlacanja(int idNacinPlacanja, String vrstaPlacanja) {
        this.idNacinPlacanja = idNacinPlacanja;
        this.vrstaPlacanja = vrstaPlacanja;
    }

    public int getIdNacinPlacanja() {
        return idNacinPlacanja;
    }

    public void setIdNacinPlacanja(int idNacinPlacanja) {
        this.idNacinPlacanja = idNacinPlacanja;
    }

    public String getVrstaPlacanja() {
        return vrstaPlacanja;
    }

    public void setVrstaPlacanja(String vrstaPlacanja) {
        this.vrstaPlacanja = vrstaPlacanja;
    }

    @Override
    public String toString() {
        return "NacinPlacanja{" + "idNacinPlacanja=" + idNacinPlacanja + ", vrstaPlacanja=" + vrstaPlacanja + '}';
    }
    
}
