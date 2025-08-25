/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Zoki
 */
public class PokreniServer extends Thread {

    @Override
    public void run() {
       
        ObradaKlijenta nit = null;
        try {
            try {
                ServerSocket serverski = new ServerSocket(9000);
                System.out.println("CEKAMO KLIJENTA");
                while (true) {
                    Socket s = serverski.accept();
                    System.out.println("Klijent se povezao");
                    nit = new ObradaKlijenta(s);
                    nit.start();
                }

            } catch (SocketException ex) {
                nit.interrupt();
                System.out.println("Klijent se odvezao");
            }
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    
}
