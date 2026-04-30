package com.bankingsystem;

public class ClientDetails  {

    private String name;
    private String address;
    private String email;
    private long phoneNumber;
    private boolean isEmployed;

    public ClientDetails ( String name, String address, String email, long phoneNumber, boolean isEmployed) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isEmployed = isEmployed;
    }

    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public String getEmail() {
        return email;
    }
    public long getPhoneNumber() {
        return phoneNumber;
    }
    public boolean isEmployed() {
        return isEmployed;
    }

    public void setName (String name) {
        this.name = name;
    }
    public void setAddress( String address) {
        this.address = address;
    }
    public void email ( String email){
        this.email = email;
    }
    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void setEmployed(boolean isEmployed) {
        this.isEmployed = isEmployed;
    }
}
