
package com.logistics.gui;

import com.logistics.service.ParcelManager;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private ParcelManager manager;

    public DashboardFrame(ParcelManager manager) {

        this.manager = manager;

        setTitle("Logistics and Parcel Tracking System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JLabel heading = new JLabel(
                "LOGISTICS AND PARCEL TRACKING SYSTEM",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 18));

        JButton bookButton = new JButton("Book Parcel");
        JButton trackButton = new JButton("Track Parcel");
        JButton updateButton = new JButton("Update Status");
        JButton viewButton = new JButton("View All Parcels");
        JButton logoutButton = new JButton("Logout");

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 40, 20, 40)
        );

        panel.add(bookButton);
        panel.add(trackButton);
        panel.add(updateButton);
        panel.add(viewButton);
        panel.add(logoutButton);

        add(heading, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        bookButton.addActionListener(e ->
                new BookingFrame(manager));

        trackButton.addActionListener(e ->
                new TrackingFrame(manager));

        updateButton.addActionListener(e ->
                new UpdateStatusFrame(manager));

        viewButton.addActionListener(e ->
                new ViewParcelsFrame(manager));

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame(manager);
        });

        setVisible(true);
    }
}
