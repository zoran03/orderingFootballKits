/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;

/**
 *
 * @author Zoki
 */
public class KlijentskiZahtev implements Serializable{
    private int operacija;
    private Object parametar; 

    public KlijentskiZahtev(int operacija, Object param) {
        this.operacija = operacija;
        this.parametar = param;
    }
    

    public KlijentskiZahtev() {
    }

    public int getOperacija() {
        return operacija;
    }

    public void setOperacija(int operacija) {
        this.operacija = operacija;
    }

    public Object getParam() {
        return parametar;
    }

    public void setParam(Object param) {
        this.parametar = param;
    }
}
