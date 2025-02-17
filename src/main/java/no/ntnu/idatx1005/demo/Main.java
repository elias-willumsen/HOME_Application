package no.ntnu.idatx1005.demo;

import no.ntnu.idatx1005.demo.view.MyWindow;

/**
 * Use this class to start the application
 * @author nilstes
 */
public class Main {

    /**
     * Main method for my application
     */
    public static void main(String[] args) throws Exception {
        MyWindow window = new MyWindow("The Window");
        window.setVisible(true);
   }  
}
