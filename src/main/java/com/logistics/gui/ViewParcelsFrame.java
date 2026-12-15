
package com.logistics.gui;

import com.logistics.model.Parcel;
import com.logistics.service.ParcelManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewParcelsFrame extends JFrame {

    public ViewParcelsFrame(ParcelManager manager) {

        setTitle("All Parcels");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setMargin(new Insets(10, 10, 10, 10));

        ArrayList<Parcel> parcels = manager.getAllParcels();

        if (parcels.isEmpty()) {

            area.setText("No parcels booked yet.");

        } else {

            for (Parcel parcel : parcels) {

                area.append("Tracking ID: "
                        + parcel.getTrackingId() + "\n");

                area.append("Customer: "
                        + parcel.getCustomer().getName() + "\n");

                area.append("Source: "
                        + parcel.getSource() + "\n");

                area.append("Destination: "
                        + parcel.getDestination() + "\n");

                area.append("Weight: "
                        + parcel.getWeight() + " kg\n");

                area.append("Status: "
                        + parcel.getStatus() + "\n");

                area.append("--------------------------\n");
            }
        }

        add(new JScrollPane(area), BorderLayout.CENTER);

        setVisible(true);
    }
}
