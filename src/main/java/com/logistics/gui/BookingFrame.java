
package com.logistics.gui;

import com.logistics.model.Customer;
import com.logistics.service.ParcelManager;

import javax.swing.*;
import java.awt.*;

public class BookingFrame extends JFrame {

    private ParcelManager manager;

    public BookingFrame(ParcelManager manager) {

        this.manager = manager;

        setTitle("Book Parcel");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        JTextField nameField = new JTextField(15);
        JTextField phoneField = new JTextField(15);
        JTextField addressField = new JTextField(15);
        JTextField sourceField = new JTextField(15);
        JTextField destinationField = new JTextField(15);
        JTextField weightField = new JTextField(15);

        JButton bookButton = new JButton("Book Parcel");

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panel.add(new JLabel("Customer Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        panel.add(new JLabel("Address:"));
        panel.add(addressField);

        panel.add(new JLabel("Source:"));
        panel.add(sourceField);

        panel.add(new JLabel("Destination:"));
        panel.add(destinationField);

        panel.add(new JLabel("Weight (kg):"));
        panel.add(weightField);

        panel.add(new JLabel(""));
        panel.add(bookButton);

        add(panel);

        bookButton.addActionListener(e -> {

            try {

                String name = nameField.getText().trim();
                String phone = phoneField.getText().trim();
                String address = addressField.getText().trim();
                String source = sourceField.getText().trim();
                String destination = destinationField.getText().trim();

                double weight = Double.parseDouble(
                        weightField.getText().trim()
                );

                if (name.isEmpty() || phone.isEmpty()
                        || address.isEmpty() || source.isEmpty()
                        || destination.isEmpty() || weight <= 0) {

                    throw new IllegalArgumentException(
                            "Please enter valid details."
                    );
                }

                Customer customer = new Customer(
                        1, name, phone, address
                );

                manager.bookParcel(
                        customer, source, destination, weight
                );

                //System.out.println("Parcel booked successfully!");
                System.out.println("Status: Booked");
                System.out.println();

                JOptionPane.showMessageDialog(
                        this, "Parcel booked successfully!"
                );

                dispose();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this, "Please enter a valid weight."
                );

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                        this, ex.getMessage()
                );
            }
        });

        setVisible(true);
    }
}
