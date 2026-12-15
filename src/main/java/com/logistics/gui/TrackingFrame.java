
package com.logistics.gui;

import com.logistics.model.Parcel;
import com.logistics.service.ParcelManager;

import javax.swing.*;
import java.awt.*;

public class TrackingFrame extends JFrame {

    public TrackingFrame(ParcelManager manager) {

        setTitle("Track Parcel");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        JLabel label = new JLabel("Enter Tracking ID:");

        JTextField trackingField = new JTextField(15);

        JButton trackButton = new JButton("Track");

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panel.add(label);
        panel.add(trackingField);

        panel.add(new JLabel(""));
        panel.add(trackButton);

        add(panel);

        trackButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(
                        trackingField.getText().trim()
                );

                Parcel parcel = manager.findParcel(id);

                if (parcel != null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Parcel Found!\nTracking ID: "
                                    + parcel.getTrackingId()
                                    + "\nStatus: " + parcel.getStatus()
                    );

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
