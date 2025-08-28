package com.tnsif.mallManagement.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Mall {

    @Id
    @Column(name = "mall_id")
    private int mallId;

    @Column(name = "mall_name", nullable = false)
    private String mallName;

    @Column(name = "location", nullable = false)
    private String location;

    @Column(name = "owner_name")
    private String ownerName;

    @Column(name = "total_shops")
    private int totalShops;

    @Column(name = "contact_number")
    private String contactNumber;   // ✅ 6th variable

    public Mall() {
        super();
    }

    public Mall(int mallId, String mallName, String location, String ownerName, int totalShops, String contactNumber) {
        super();
        this.mallId = mallId;
        this.mallName = mallName;
        this.location = location;
        this.ownerName = ownerName;
        this.totalShops = totalShops;
        this.contactNumber = contactNumber;
    }

    public int getMallId() {
        return mallId;
    }

    public void setMallId(int mallId) {
        this.mallId = mallId;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getTotalShops() {
        return totalShops;
    }

    public void setTotalShops(int totalShops) {
        this.totalShops = totalShops;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}
