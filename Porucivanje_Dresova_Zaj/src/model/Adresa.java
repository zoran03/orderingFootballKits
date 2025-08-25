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
public class Adresa implements OpstiDomenskiObjekat{
    private int idAdresa;
    private String grad;
    private String ulica;

    public Adresa() {
    }

    public Adresa(int idAdresa, String grad, String ulica) {
        this.idAdresa = idAdresa;
        this.grad = grad;
        this.ulica = ulica;
    }

    public int getIdAdresa() {
        return idAdresa;
    }

    public void setIdAdresa(int idAdresa) {
        this.idAdresa = idAdresa;
    }

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
    }

    public String getUlica() {
        return ulica;
    }

    public void setUlica(String ulica) {
        this.ulica = ulica;
    }

    @Override
    public String vrednostAtr() {
        return "'"+grad + "','" + ulica + "'" ;
    }

    @Override
    public String promeniVrednostAtr() {
        return "grad='" + grad + "', " +
           "ulica='" + ulica + "'";
    }

    @Override
    public String vratiNazivTabele() {
        return "adresa";
    }

    @Override
    public String vratiWhereUslov() {
        return "idAdresa=" + idAdresa;
    }

    @Override
    public String vratiNazivPoKoloni(int column) {
        String[] kolone = {"idAdresa","grad","ulica"};
        return kolone[column];
    }

    @Override
    public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idAdresa='"+idAdresa+"'";
    }

    @Override
    public String vratiNaziveKolona() {
        return "grad,ulica";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();

    while (rs.next()) {
        Adresa a = new Adresa();
        a.setIdAdresa(rs.getInt("idAdresa"));
        a.setGrad(rs.getString("grad"));
        a.setUlica(rs.getString("ulica"));
        
        

        lista.add(a);
    }

    return lista;
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alias() {
        return "a";
    }
    
}
