
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {

    String pin;
    JTextField textField;

    JButton b1, b2;

    Withdrawl(String pin) {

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

        JLabel label1 = new JLabel("MAXIMUM WITHDRAWAL IS RS.10,000");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(460, 180, 700, 35);
        l3.add(label1);

        JLabel label2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(460, 220, 400, 35);
        l3.add(label2);

        textField = new JTextField();
        textField.setBackground(new Color(65, 125, 128));
        textField.setForeground(Color.WHITE);
        textField.setBounds(460, 260, 320, 25);
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        l3.add(textField);

        b1 = new JButton("WITHDRAW");
        b1.setBounds(700, 362, 150, 35);
        b1.setBackground(new Color(65, 125, 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(700, 406, 150, 35);
        b2.setBackground(new Color(65, 125, 128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        l3.add(b2);

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {

            try {

                String amount = textField.getText().trim();

                // Empty Amount Validation
                if (amount.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter the Amount you want to withdraw"
                    );

                    return;
                }

                // Numeric Validation
                if (!amount.matches("[0-9]+")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter a valid numeric amount"
                    );

                    return;
                }

                int withdrawAmount = Integer.parseInt(amount);

                // Amount Validation
                if (withdrawAmount <= 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter an amount greater than zero"
                    );

                    return;
                }

                // Maximum Withdrawal Validation
                if (withdrawAmount > 10000) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Maximum withdrawal is Rs. 10,000"
                    );

                    return;
                }

                Conn c = new Conn();

                ResultSet resultSet = c.statement.executeQuery(
                        "SELECT * FROM bank WHERE pin = '" + pin + "'"
                );

                int balance = 0;

                while (resultSet.next()) {

                    if (resultSet.getString("type")
                            .equalsIgnoreCase("Deposit")) {

                        balance += Integer.parseInt(
                                resultSet.getString("amount")
                        );

                    } else {

                        balance -= Integer.parseInt(
                                resultSet.getString("amount")
                        );
                    }
                }

                // Insufficient Balance Validation
                if (balance < withdrawAmount) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Insufficient Balance"
                    );

                    return;
                }

                Date date = new Date();

                // Insert Withdrawal Record
                c.statement.executeUpdate(
                        "INSERT INTO bank VALUES('" +
                                pin + "','" +
                                date + "','Withdrawal','" +
                                withdrawAmount + "')"
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Rs. " + withdrawAmount +
                                " Debited Successfully"
                );

                setVisible(false);
                dispose();

                new main_Class(pin);

            } catch (NumberFormatException E) {

                JOptionPane.showMessageDialog(
                        null,
                        "Amount is too large or invalid"
                );

            } catch (Exception E) {

                E.printStackTrace();

                JOptionPane.showMessageDialog(
                        null,
                        "Database Error: " + E.getMessage()
                );
            }

        } else if (e.getSource() == b2) {

            setVisible(false);
            dispose();

            new main_Class(pin);
        }
    }

    public static void main(String[] args) {

        new Withdrawl("");
    }
}
