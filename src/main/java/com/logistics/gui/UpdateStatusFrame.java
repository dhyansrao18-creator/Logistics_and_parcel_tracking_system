
package com.logistics.gui;

import com.logistics.model.Parcel;
import com.logistics.service.ParcelManager;

import javax.swing.*;
import java.awt.*;

public class UpdateStatusFrame extends JFrame {

    public UpdateStatusFrame(ParcelManager manager) {

        setTitle("Update Parcel Status");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        JTextField trackingField = new JTextField(15);

        String[] statuses = {
                "Booked",
                "Dispatched",
                "In Transit",
                "Out For Delivery",
                "Delivered"
        };

        JComboBox<String> statusBox =
                new JComboBox<>(statuses);

        JButton updateButton = new JButton("Update Status");

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panel.add(new JLabel("Tracking ID:"));
        panel.add(trackingField);

        panel.add(new JLabel("New Status:"));
        panel.add(statusBox);

        panel.add(new JLabel(""));
        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(
                        trackingField.getText().trim()
                );

                Parcel parcel = manager.findParcel(id);

                if (parcel != null) {

                    String status =
                            (String) statusBox.getSelectedItem();

                    manager.updateStatus(id, status);

                    if (status.equals("Delivered")) {
                        System.out.println("Your parcel has been successfully delivered!");
                        System.out.println("----- Parcel Tracking Completed -----");
                    }

                    System.out.println();


                    JOptionPane.showMessageDialog(
                            this, "Status Updated Successfully!"
                    );

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Parcel Not Found!"
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this, "Enter a valid Tracking ID!"
                );
            }
        });

        setVisible(true);
    }
}
