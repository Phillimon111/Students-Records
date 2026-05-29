package com.bankingsystem;

public class ClientDetails {

    private String name;
    private String address;
    private String email;
    private long phoneNumber;
    private boolean isEmployed;             //5-9 properties/fields of the client.

    // Default constructor
    public ClientDetails() {        // Initialises the properties
        this.name = "Unknown";
        this.address = "Not provided";
        this.email = "Not provided";
        this.phoneNumber = 0L;
        this.isEmployed = false;
    }

    // Parameterised constructor
    public ClientDetails(String inputName, String inputaddress, String inputemail, long inputphoneNumber, boolean inputisEmployed) {
        this.name = inputName;
        this.address = inputaddress;
        this.email = inputemail;
        this.phoneNumber = inputphoneNumber;
        this.isEmployed = inputisEmployed;
    }

    // Getters
    public String getName()        { return name; }
    public String getAddress()     { return address; }
    public String getEmail()       { return email; }
    public long getPhoneNumber()   { return phoneNumber; }
    public boolean isEmployed()    { return isEmployed; }

    // Setters — private fields changed only through these methods (encapsulation)
    public void setName(String name)               { this.name = name; }
    public void setAddress(String address)         { this.address = address; }
    public void setEmail(String email)             { this.email = email; }
    public void setPhoneNumber(long phoneNumber)   { this.phoneNumber = phoneNumber; }
    public void setEmployed(boolean isEmployed)    { this.isEmployed = isEmployed; }
}