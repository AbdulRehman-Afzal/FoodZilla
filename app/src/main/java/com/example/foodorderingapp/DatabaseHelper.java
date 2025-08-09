package com.example.foodorderingapp;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "FoodZilla.db";
    private static final int DATABASE_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createCartTable = "CREATE TABLE IF NOT EXISTS Cart (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "food_id INTEGER, " +
                "name TEXT, " +
                "price INTEGER, " +
                "quantity INTEGER, "+
                "imageResId INTEGER)";

        db.execSQL(createCartTable);

        String createOrdersTable = "CREATE TABLE IF NOT EXISTS Orders (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "userEmail TEXT, " +
                "items TEXT, " +
                "totalPrice INTEGER, " +
                "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP)";

        db.execSQL(createOrdersTable);

        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                 "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                 "username TEXT UNIQUE, " +
                 "email TEXT, password TEXT)";

        db.execSQL(createUsersTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Cart");
        db.execSQL("DROP TABLE IF EXISTS Orders");
        onCreate(db);
    }

    public void addToCart(int foodId, String name, int price, int quantity, int imageResId) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Cart WHERE food_id = ?", new String[]{String.valueOf(foodId)});

        if (cursor.moveToFirst()) {
            @SuppressLint("Range") int existingQty = cursor.getInt(cursor.getColumnIndex("quantity"));
            ContentValues values = new ContentValues();
            values.put("quantity", existingQty + quantity);
            db.update("Cart", values, "food_id=?", new String[]{String.valueOf(foodId)});
        } else {
            ContentValues values = new ContentValues();
            values.put("food_id", foodId);
            values.put("name", name);
            values.put("price", price);
            values.put("quantity", quantity);
            values.put("imageResId", imageResId);
            db.insert("Cart", null, values);
        }

        cursor.close();
    }

    public void removeFromCart(int foodId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Cart", "food_id=?", new String[]{String.valueOf(foodId)});
        db.close();
    }

    public boolean insertOrder(String userEmail, String items, int totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("userEmail", userEmail);
        values.put("items", items);
        values.put("totalPrice", totalPrice);
        long result = db.insert("Orders", null, values);
        return result != -1;
    }

    public void clearCart() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM Cart");
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Orders", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String userEmail = cursor.getString(1);
                String items = cursor.getString(2);
                int total = cursor.getInt(3);

                orders.add(new Order(id, userEmail, items, total));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return orders;
    }

    public void confirmOrder(int id) {
    }

    public void deleteOrder(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Orders", "id=?", new String[]{String.valueOf(id)});
    }

    public boolean insertUser(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("email", email);
        values.put("password", password);
        long result = -1;
        try {
            result = db.insertOrThrow("users", null, values);
        } catch (SQLiteConstraintException e) {
            return false;
        }
        return result != -1;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public String getEmailByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT email FROM users WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String email = cursor.getString(0);
            cursor.close();
            return email;
        }
        cursor.close();
        return null;
    }
}