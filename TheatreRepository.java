package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "theatres")
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "theatre_gen")
    @TableGenerator(name = "theatre_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "theatre_id", allocationSize = 1)
    private int theatreId;

    private String theatreName;
    private String location;
    private String address;
    private String phoneNumber;
    private int totalScreens;

    public Theatre() {}

    // Same constructor as original
    public Theatre(String theatreName, String location, String address, int totalScreens) {
        this.theatreName = theatreName;
        this.location = location;
        this.address = address;
        this.totalScreens = totalScreens;
    }

    // Getters & Setters
    public int getTheatreId() { return theatreId; }
    public void setTheatreId(int theatreId) { this.theatreId = theatreId; }

    public String getTheatreName() { return theatreName; }
    public void setTheatreName(String theatreName) { this.theatreName = theatreName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public int getTotalScreens() { return totalScreens; }
    public void setTotalScreens(int totalScreens) { this.totalScreens = totalScreens; }
}
