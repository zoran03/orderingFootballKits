/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import model.OpstiDomenskiObjekat;

/**
 *
 * @author lukad
 */
public class BrokerBazePodataka implements IBrokerBazePodataka {

    private final String imeBaze;
    private Connection konekcija;
    

    public BrokerBazePodataka(String imeBaze) {
        this.imeBaze = imeBaze;
    }

    @Override
    public boolean napraviKonekciju() {
        String url;
        try {
            url = "jdbc:mysql://localhost:3306/" + imeBaze;
            konekcija = DriverManager.getConnection(url, "root","");
            konekcija.setAutoCommit(false);

        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
        return true;
    }

    @Override
    public boolean kreirajSlog(OpstiDomenskiObjekat odo) {
        String upit = "INSERT INTO `"+ imeBaze +"`.`" + odo.vratiNazivTabele() + "` (" +odo.vratiNaziveKolona()+ ") VALUES (" + odo.vrednostAtr() + ")";
        return izvrsiAzuriranje(upit);
    }

    @Override
    public boolean azurirajSlog(OpstiDomenskiObjekat odo, OpstiDomenskiObjekat stariOdo) {
        String upit = "UPDATE `"+imeBaze+"`.`" + odo.vratiNazivTabele() + "` SET " + odo.promeniVrednostAtr()+ " WHERE " + stariOdo.vratiWhereUslov();
        return izvrsiAzuriranje(upit);
    }

    @Override
    public boolean azurirajSlog(OpstiDomenskiObjekat odo) {
        String upit = "UPDATE `" + imeBaze +"`.`" + odo.vratiNazivTabele() + "` SET " + odo.promeniVrednostAtr()+ " WHERE " + odo.vratiWhereUslov();
        return izvrsiAzuriranje(upit);
    }

    @Override
    public boolean azurirajSlog2(OpstiDomenskiObjekat odo) {
        String upit = "UPDATE `" + imeBaze +"`.`" + odo.vratiNazivTabele() + "` SET " + odo.promeniVrednostAtr()+ " WHERE " + odo.vratiPrimarniKljuc();
        return izvrsiAzuriranje(upit);
    }
    

    @Override
    public boolean obrisiSlog(OpstiDomenskiObjekat odo) {
        String upit = "DELETE FROM `" + imeBaze +"`.`"  + odo.vratiNazivTabele() + "` WHERE " + odo.vratiWhereUslov();
        return izvrsiAzuriranje(upit);
    }

    @Override
    public boolean obrisiSlogove(OpstiDomenskiObjekat odo, String where) {
        String upit = "DELETE FROM `" + imeBaze +"`.`"  + odo.vratiNazivTabele() + "` WHERE " + where;
        return izvrsiAzuriranje(upit);
    }

    @Override
    public OpstiDomenskiObjekat pronadjiSlog(OpstiDomenskiObjekat odo) {
        ResultSet rs = null;
        Statement statement = null;
        String upit = "SELECT * FROM `" + imeBaze +"`.`"  + odo.vratiNazivTabele() + "` AS "+ odo.alias() + " " + odo.join()+ " WHERE " + odo.vratiWhereUslov();
        boolean signal;

        try {
            statement = konekcija.createStatement();
            rs = statement.executeQuery(upit);
            signal = rs.next();
            if (signal == true) {
                odo = odo.vratiNoviSlog(rs);
            } else {
                odo = null;
            }

        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return odo;
    }

    @Override
    public List<OpstiDomenskiObjekat> pronadjiSlog(OpstiDomenskiObjekat odo, String where) {
        ResultSet rs = null;
        Statement statement = null;
        String upit = "SELECT * FROM `" + imeBaze +"`.`"  + odo.vratiNazivTabele()+ "` AS " + odo.alias() + " " + odo.join()  + " WHERE " + where;
        List<OpstiDomenskiObjekat> lista = new LinkedList<>();

        try {
            statement = konekcija.createStatement();
            rs = statement.executeQuery(upit);
            while (rs.next()) {
                lista.add(odo.vratiNoviSlog(rs));
            }

        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            ugasi(null, statement, rs);
        }
        return lista;
    }

    @Override
    public boolean commitTransakcija() {
        try {
            konekcija.commit();
        } catch (SQLException ex) {
            return false;
        }
        return true;
    }

    @Override
    public boolean rollbackTransakcija() {
        try {
            konekcija.rollback();
        } catch (SQLException ex) {
            return false;
        }
        return true;
    }

    @Override
    public void zatvoriKonekciju() {
        ugasi(konekcija, null, null);
    }

    @Override
    public OpstiDomenskiObjekat vratiSlog(OpstiDomenskiObjekat odo, int index) {
        ResultSet rs = null;
        Statement statement = null;
        int brojSlogova = 0;
        String upit = "SELECT * FROM `" + imeBaze +"`.`"  + odo.vratiNazivTabele() + "` ORDER BY " + odo.vratiNazivPoKoloni(0) + " ASC LIMIT " + index + ",1";
        boolean signal;

        try {
            statement = konekcija.createStatement();
            rs = statement.executeQuery(upit);
            signal = rs.next();
            if (signal == true) {
                odo = odo.vratiNoviSlog(rs);
            } else {
                odo = null;
            }

        } catch (SQLException ex) {
            odo = null;
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            ugasi(null, statement, rs);
        }
        return odo;
    }
    public ArrayList<OpstiDomenskiObjekat> vratiSve(OpstiDomenskiObjekat objekat) throws SQLException {
        String upit = "SELECT * FROM " + objekat.vratiNazivTabele() + " " + objekat.alias()
                + " " + objekat.join() + " ";
        System.out.println(upit);
        Statement st = konekcija.createStatement();
        ResultSet rs = st.executeQuery(upit);
        return (ArrayList<OpstiDomenskiObjekat>) objekat.vratiSve(rs);
    }

    @Override
    public int vratiBrojSloga(OpstiDomenskiObjekat odo) {
        ResultSet rs = null;
        Statement statement = null;
        int brojRedova = 0;
        String upit = "SELECT * FROM `" + imeBaze + "`.`"  + odo.vratiNazivTabele() + "`;";
        boolean signal;

        try {
            statement = konekcija.createStatement();
            rs = statement.executeQuery(upit);
            if (rs.last()) {
                brojRedova = rs.getRow();
            }

        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            ugasi(null, statement, rs);
        }
        return brojRedova;
    }

    @Override
    public int vratiPozicijuSloga(OpstiDomenskiObjekat odo) {
        ResultSet rs = null;
        Statement statement = null;
        String upit = "SELECT (COUNT(*)) as pozicija FROM `" + imeBaze +"`.`"  + odo.vratiNazivTabele() + "` WHERE " + odo.vratiNazivPoKoloni(0) + " < " + odo.vratiPrimarniKljuc();
        boolean signal;
        try {
            statement = konekcija.createStatement();
            rs = statement.executeQuery(upit);
            signal = rs.next();
            if(signal == true) {
                return Integer.parseInt(rs.getString("pozicija"));
            }

        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }finally {
            ugasi(null, statement, rs);
        }
        return -1;

    }

    

    @Override
    public boolean bazaPovezana() {

        try {
            if (konekcija == null) {
                return false;
            }
            if (konekcija.isClosed()) {
                return false;
            }
        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
        return true;
    }

    public boolean izvrsiAzuriranje(String upit) {
        Statement statement = null;
        boolean signal = false;
        try {
            statement = konekcija.createStatement();
            int brRedova = statement.executeUpdate(upit);
            if (brRedova > 0) {
                signal = true;
            }
        } catch (SQLException ex) {
            System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            signal = false;
        } finally {
            ugasi(null, statement, null);;
        }
        return signal;
    }

    public void ugasi(Connection konekcija, Statement statement, ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException ex) {
                System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }

        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException ex) {
                System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }

        if (konekcija != null) {
            try {
                konekcija.close();
            } catch (SQLException ex) {
                System.getLogger(BrokerBazePodataka.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

}
