package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected String manufacturer;
    protected double price;
    protected String serialNumber;
    
    public Device(String manufacturer, double price, String serialNumber) {
        this.manufacturer = manufacturer;
        this.price = price;
        this.serialNumber = serialNumber;
    }
    
    public String getManufacturer() { return manufacturer; }
    public double getPrice() { return price; }
    public String getSerialNumber() { return serialNumber; }
    
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public void setPrice(double price) { this.price = price; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
}
