package com.example.meditrack.medicines;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class MedicineDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "medicines.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_NAME = "medicines";

    public MedicineDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // ================= CREATE TABLE =================
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "batch TEXT," +
                "expiry TEXT," +
                "quantity INTEGER," +
                "price REAL" +
                ")";
        db.execSQL(CREATE_TABLE);
    }

    // ================= UPGRADE =================
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ================= INSERT =================
    public void insertMedicine(String name, String batch,
                               String expiry, int qty, double price) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("batch", batch);
        cv.put("expiry", expiry);
        cv.put("quantity", qty);
        cv.put("price", price);

        db.insert(TABLE_NAME, null, cv);
    }

    // ================= GET ALL =================
    public List<MedicineModel> getAllMedicines() {
        List<MedicineModel> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (c.moveToFirst()) {
            do {
                MedicineModel m = new MedicineModel();
                m.id = c.getInt(0);
                m.name = c.getString(1);
                m.batch = c.getString(2);
                m.expiry = c.getString(3);
                m.quantity = c.getInt(4);
                m.price = c.getDouble(5);
                list.add(m);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // ================= UPDATE =================
    public void updateMedicine(MedicineModel m) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", m.name);
        cv.put("batch", m.batch);
        cv.put("expiry", m.expiry);
        cv.put("quantity", m.quantity);
        cv.put("price", m.price);

        db.update(TABLE_NAME, cv, "id=?", new String[]{String.valueOf(m.id)});
    }

    public void updateMedicine(int id, String name, String batch,
                               String expiry, int qty, double price) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("batch", batch);
        cv.put("expiry", expiry);
        cv.put("quantity", qty);
        cv.put("price", price);

        db.update(TABLE_NAME, cv, "id=?", new String[]{String.valueOf(id)});
    }

    // ================= DELETE =================
    public void deleteMedicine(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
    }
}
