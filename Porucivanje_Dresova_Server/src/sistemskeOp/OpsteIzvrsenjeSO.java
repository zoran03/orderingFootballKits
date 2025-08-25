/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemskeOp;

import baza.BrokerBazePodataka;

import java.sql.SQLException;
import model.OpstiDomenskiObjekat;


/**
 *
 * @author Danilo
 */
public abstract class OpsteIzvrsenjeSO {

    public BrokerBazePodataka bbp = new BrokerBazePodataka("porucivanjedresova");

    synchronized public boolean opsteIzvrsenjeSO(OpstiDomenskiObjekat odo) throws SQLException {
        boolean signal = false;
        try {
            bbp.napraviKonekciju();
            boolean ogranicenjaZadovoljena = proveriOgranicenja(odo);
            if (ogranicenjaZadovoljena) {
                signal = izvrsiSO(odo);
                if (signal == true) {
                    bbp.commitTransakcija();
                }
            }
            return signal;
        } catch (Exception ex) {
            bbp.rollbackTransakcija();
        } finally {
            bbp.zatvoriKonekciju();
        }
        return signal;
    }

    abstract public boolean proveriOgranicenja(OpstiDomenskiObjekat odo) throws Exception;

    abstract public boolean izvrsiSO(OpstiDomenskiObjekat odo) throws Exception;

}
