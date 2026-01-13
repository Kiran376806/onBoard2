package com.example.meditrack.medicines;

public class MedicineModel {
    public int id;             // ← add this
    public String name;
    public String batch;
    public String expiry;
    public int quantity;
    public double price;
    public String dateAdded;

    // Full constructor
    public MedicineModel(int id, String name, String batch, String expiry,
                         int quantity, double price, String dateAdded) {
        this.id = id;
        this.name = name;
        this.batch = batch;
        this.expiry = expiry;
        this.quantity = quantity;
        this.price = price;
        this.dateAdded = dateAdded;
    }

    // Constructor without id (for inserting new records)
    public MedicineModel(String name, String batch, String expiry,
                         int quantity, double price, String dateAdded) {
        this.name = name;
        this.batch = batch;
        this.expiry = expiry;
        this.quantity = quantity;
        this.price = price;
        this.dateAdded = dateAdded;
    }

    // Simpler constructor
    public MedicineModel(String name, String batch, String expiry, int quantity) {
        this.name = name;
        this.batch = batch;
        this.expiry = expiry;
        this.quantity = quantity;
        this.price = 0;
        this.dateAdded = "";
    }

    // ✅ Add a no-argument constructor for SQLite fetch
    public MedicineModel() {}
}
