
package com.logistics.service;

import com.logistics.model.Customer;
import com.logistics.model.Parcel;
import java.util.ArrayList;

public class ParcelManager {

    private ArrayList<Parcel> parcels = new ArrayList<>();
    private static int nextTrackingId = 1001;

    public void bookParcel(Customer customer,
                           String source,
                           String destination,
                           double weight) {

        Parcel parcel = new Parcel(
                nextTrackingId++,
                customer,
                source,
                destination,
                weight
        );

        parcels.add(parcel);

        System.out.println("Parcel booked successfully!");
        System.out.println("Tracking ID: " + parcel.getTrackingId());
    }
    public ArrayList<Parcel> getAllParcels() {
        return parcels;
    }
    public Parcel findParcel(int trackingId) {
        for (Parcel parcel : parcels) {
            if (parcel.getTrackingId() == trackingId) {
                return parcel;
            }
        }
        return null;
    }

    public void updateStatus(int trackingId, String status) {
        Parcel parcel = findParcel(trackingId);

        if (parcel != null) {
            parcel.setStatus(status);

            System.out.println("Parcel status updated!");
            System.out.println("Tracking ID: " + trackingId);
            System.out.println("New Status: " + status);

        } else {
            System.out.println("Parcel not found!");
        }
    }

    public void displayAllParcels() {
        for (Parcel parcel : parcels) {
            parcel.displayParcel();
            System.out.println("--------------------");
        }
    }
}
