package com.example.meditrack.medicines;

public class MedicineModel {

    public int id;
    public String name;
    public String batch;
    public String expiry;
    public int quantity;
    public double price;
    public String dateAdded; // "dd/MM/yyyy" format


    // ✅ REQUIRED EMPTY CONSTRUCTOR
    public MedicineModel() {
    }

    // ✅ REQUIRED PARAMETERIZED CONSTRUCTOR
    public MedicineModel(int id, String name, String batch,
                         String expiry, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.batch = batch;
        this.expiry = expiry;
        this.quantity = quantity;
        this.price = price;
    }
}
