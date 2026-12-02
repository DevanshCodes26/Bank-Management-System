
package bank.management.system;

import javax.swing.*;

public class main_Class extends JFrame {

    String pin;

    main_Class(String pin) {

        this.pin = pin;

        setTitle("Bank Management System");
        setSize(800, 600);
        setLocation(350, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
