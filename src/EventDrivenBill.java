package comparison;

import javax.swing.*;
import java.awt.*;

/** Event-driven style: the program waits, and user actions trigger code. */
public class EventDrivenBill {

    private static final double INSPECTION_FEE = 800.0;

    private static void main(String[] args){
        SwingUtilities.invokeLater(EventDrivenBill::createWindow);
    }

    private static void createWindow(){
        JFrame frame = new JFrame("Repair bill calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 1, 5, 5));

        JLabel prompt = new JLabel("Charges: devices separated by ';', services by ',' (e.g. 15000;12000)");
        JTextField input = new JTextField("15000;12000");
        JButton button = new JButton("Calculate buill");
        JLabel result = new JLabel(" ");

        // The event handler: this code runs only when the button is clicked
        button.addActionListener(event -> {
            try {
                double subtotal = 0;
                for (String deviceText : input.getText().split(";")) {
                    subtotal += INSPECTION_FEE;
                    for (String charge : deviceText.split(",")){
                        double value = Double.parseDouble(charge.trim());
                        if (value <= 0){
                            throw new NumberFormatException("non-positive");
                        }
                        subtotal += value;
                    }
                }
                double discount = subtotal > 25000.0 ? subtotal * 0.10 : 0;
                result.setText(String.format("Subtotal %,.2f | Discount %,.2f | Final %,.2f", subtotal, discount, subtotal - discount));

            } catch (NumberFormatException e){
                result.setText("Invalid input. Use positive number only.");
            }

        });

        frame.add(prompt);
        frame.add(input);
        frame.add(button);
        frame.add(result);
        frame.setSize(520, 200);
        frame.setVisible(true);
    }
}
