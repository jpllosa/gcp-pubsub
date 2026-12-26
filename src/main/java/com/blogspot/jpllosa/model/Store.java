package com.blogspot.jpllosa.model;

public class Store {
    private String name;
    private String address;

    public Store(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Store{name='" + name + "', address='" + address + "'}";
    }
}