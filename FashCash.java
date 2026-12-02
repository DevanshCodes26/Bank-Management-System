
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FashCash extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6, b7;
    String pin;

    FashCash(String pin) {

        this.pin = pin;

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("icon/atm2.png")
        );

        Image i2 = i1.getImage().getScaledInstance(
                1550, 830, Image.SCALE_DEFAULT
        );

        ImageIcon i3 = new ImageIcon(i2);

        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1550, 830);
        add(l3);

        JLabel label = new JLabel("SELECT WITHDRAWAL AMOUNT");
        label.setBounds(445, 180, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 23));
        l3.add(label);

        b1 = new JButton("Rs. 100");
        b2 = new JButton("Rs. 500");
        b3 = new JButton("Rs. 1000");
        b4 = new JButton("Rs. 2000");
        b5 = new JButton("Rs. 5000");
        b6 = new JButton("Rs. 10000");
        b7 = new JButton("BACK");

        JButton[] buttons = {b1, b2, b3, b4, b5, b6, b7};

        int[][] positions = {
                {410, 274},
                {700, 274},
                {410, 318},
                {700, 318},
                {410, 362},
                {700, 362},
                {700, 406}
        };

        for (int i = 0; i < buttons.length; i++) {

            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBackground(new Color(65, 125, 128));
            buttons[i].setBounds(
                    positions[i][0],
                    positions[i][1],
                    150,
                    35
            );

            buttons[i].addActionListener(this);
            l3.add(buttons[i]);
        }

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b7) {

            setVisible(false);
            dispose();
            new main_Class(pin);
            return;
        }

        String amount = ((JButton) e.getSource())
                .getText().substring(4);

        Conn c = new Conn();

        Date date = new Date();

        try {

            ResultSet resultSet = c.statement.executeQuery(
                    "SELECT * FROM bank WHERE pin = '" + pin + "'"
            );

            int balance = 0;

            while (resultSet.next()) {

                if (resultSet.getString("type").equalsIgnoreCase("Deposit")) {

                    balance += Integer.parseInt(
                            resultSet.getString("amount")
                    );

                } else {

                    balance -= Integer.parseInt(
                            resultSet.getString("amount")
                    );
                }
            }

            if (balance < Integer.parseInt(amount)) {

                JOptionPane.showMessageDialog(
                        null,
                        "Insufficient Balance"
                );

                return;
            }

            c.statement.executeUpdate(
                    "INSERT INTO bank VALUES('" +
                            pin + "','" +
                            date + "','Withdrawal','" +
                            amount + "')"
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Rs. " + amount + " Debited Successfully"
            );

            setVisible(false);
            dispose();

            new main_Class(pin);

        } catch (Exception E) {

            E.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database Error: " + E.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        new FashCash("");
    }
}
