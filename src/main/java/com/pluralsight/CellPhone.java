package com.pluralsight;

public class CellPhone {

    //encapsulate the properties for CellPhone class
    private double serialNumber;
    private String model;
    private String carrier;
    private double phoneNumber;
    private String owner;

    //generate CellPhone constructor
    public CellPhone(double serialNumber, String model, String carrier, double phoneNumber, String owner) {
        this.serialNumber = serialNumber;
        this.model = model;
        this.carrier = carrier;
        this.phoneNumber = phoneNumber;
        this.owner = owner;
    }

    //parameterless constructors (defaults?)
    public CellPhone(){
        serialNumber = 0;
        model = "";
        carrier = "";
        phoneNumber = 0;
        owner = "";
    }

    //generate getter setter methods
    public double getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(double serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public double getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(double phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "CellPhone{" +
                "serialNumber=" + serialNumber +
                ", model='" + model + '\'' +
                ", carrier='" + carrier + '\'' +
                ", phoneNumber=" + phoneNumber +
                ", owner='" + owner + '\'' +
                '}';
    }
}
