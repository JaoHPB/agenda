
package br.unigran.agenda;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;


public class Agenda {
    public static void main(String[] args) {
            // registra pasta com customizações
        FlatLaf.registerCustomDefaultsSource("themes");

        // aplica tema
        FlatDarkLaf.setup();

        new Principal().setVisible(true);
    }
    
}
