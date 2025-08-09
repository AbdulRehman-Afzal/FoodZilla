package com.example.foodorderingapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    ListView cartListView;
    TextView totalPriceTextView;
    DatabaseHelper dbHelper;
    ArrayList<CartItem> cartItems;
    Button btnPlaceOrder, btnAdminPanel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartListView = findViewById(R.id.listCart);
        totalPriceTextView = findViewById(R.id.textTotal);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        btnAdminPanel = findViewById(R.id.btnAdminPanel);
        dbHelper = new DatabaseHelper(this);

        loadCart();

        btnPlaceOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cartItems.size() == 0) {
                    Toast.makeText(CartActivity.this, "Cart is empty", Toast.LENGTH_SHORT).show();
                    return;
                }

                int totalPrice = 0;
                StringBuilder itemsSummary = new StringBuilder();

                for (CartItem item : cartItems) {
                    totalPrice += item.getPrice() * item.getQuantity();
                    itemsSummary.append(item.getName())
                            .append(" x")
                            .append(item.getQuantity())
                            .append(", ");
                }


                if (itemsSummary.length() > 2) {
                    itemsSummary.setLength(itemsSummary.length() - 2);
                }

                SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
                String userEmail = prefs.getString("user_email", "unknown");

                boolean inserted = dbHelper.insertOrder(userEmail, itemsSummary.toString(), totalPrice);

                if (inserted) {
                    dbHelper.clearCart();
                    Toast.makeText(CartActivity.this, "Order placed successfully!", Toast.LENGTH_SHORT).show();
                    loadCart(); // Refresh cart view
                } else {
                    Toast.makeText(CartActivity.this, "Failed to place order", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnAdminPanel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(CartActivity.this, AdminOrdersActivity.class));
            }
        });
    }

    private void loadCart() {
        cartItems = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Cart", null);
        int total = 0;

        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") int foodId = cursor.getInt(cursor.getColumnIndex("food_id"));
                @SuppressLint("Range") String name = cursor.getString(cursor.getColumnIndex("name"));
                @SuppressLint("Range") int price = cursor.getInt(cursor.getColumnIndex("price"));
                @SuppressLint("Range") int qty = cursor.getInt(cursor.getColumnIndex("quantity"));
                @SuppressLint("Range") int img = cursor.getInt(cursor.getColumnIndex("imageResId"));

                cartItems.add(new CartItem(foodId, name, price, qty, img));
                total += price * qty;
            } while (cursor.moveToNext());
        }

        cursor.close();

        CartAdapter adapter = new CartAdapter(this, cartItems);
        cartListView.setAdapter(adapter);
        totalPriceTextView.setText("Total: Rs." + total);
    }

    public void refreshCart() {
        loadCart();
    }
}