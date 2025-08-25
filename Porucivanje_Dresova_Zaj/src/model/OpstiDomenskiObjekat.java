/* GeneralDObject.java
 * @autor  prof. dr Sinisa Vlajic,
 * Univerzitet u Beogradu
 * Fakultet organizacionih nauka 
 * Katedra za softversko inzenjerstvo
 * Laboratorija za softversko inzenjerstvo
 * 06.11.2017
 */
package model;


import java.io.Serializable;
import java.sql.*;
import java.util.List;

// Operacije navedenog interfejsa je potrebno da implementira svaka od domenskih klasa,
// koja zeli da joj bude omogucena komunikacija sa Database broker klasom.
public interface OpstiDomenskiObjekat extends Serializable {

    abstract public String vrednostAtr();//{return "";}-

    abstract public String promeniVrednostAtr();//{return "";}-

    abstract public String vratiNazivTabele();//{return "";}

    abstract public String vratiWhereUslov();//{return "";}-

    abstract public String vratiNazivPoKoloni(int column);//{return "";}-

    abstract public OpstiDomenskiObjekat vratiNoviSlog(ResultSet rs) throws SQLException; //{return null;}-

    abstract public String vratiPrimarniKljuc();//-
    
    abstract public String vratiNaziveKolona();

    abstract public List<OpstiDomenskiObjekat> vratiSve(ResultSet rs) throws SQLException;
    
    abstract public String join();
    
    abstract public String alias();

    

}
