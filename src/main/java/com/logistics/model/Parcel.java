
package com.logistics.model;

public class Parcel {
    private int trackingId;
    private Customer customer;
    private String source;
    private String destination;
    private double weight;
    private String status;

    public Parcel(int trackingId, Customer customer,
                  String source, String destination,
                  double weight) {
        this.trackingId = trackingId;
        this.customer = customer;
        this.source = source;
        this.destination = destination;
        this.weight = weight;
        this.status = "Booked";
    }

    public int getTrackingId() {
        return trackingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public Customer getCustomer() {
        return customer;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public double getWeight() {
        return weight;
    }
    public void displayParcel() {
        System.out.println("Tracking ID: " + trackingId);
        customer.displayCustomer();
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Status: " + status);
    }
}
