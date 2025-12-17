package com.bestbuy.model;

import java.util.List;

public class StorePojo {
    private String name;
    private String state;
    private String address;
    private String zip;
    private List<Object> services;


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }


    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
}