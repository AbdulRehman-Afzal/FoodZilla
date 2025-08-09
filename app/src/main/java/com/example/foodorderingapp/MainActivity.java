package com.example.foodorderingapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.appcompat.widget.Toolbar;
import com.example.foodorderingapp.DatabaseHelper;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper dbHelper = new DatabaseHelper(this);
    ListView listView;
    Button btnViewCart;
    ArrayList<FoodItem> foodList;
    static ArrayList<FoodItem> cartList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listViewFood);
        btnViewCart = findViewById(R.id.btnViewCart);


        foodList = new ArrayList<>();
        foodList.add(new FoodItem(1, "Burger", 300, R.drawable.singleburger));
        foodList.add(new FoodItem(2, "Pizza", 560, R.drawable.pizza));
        foodList.add(new FoodItem(3, "Fries", 150, R.drawable.burgerdeal));
        foodList.add(new FoodItem(4, "Soda", 80, R.drawable.colddrink));
        foodList.add(new FoodItem(5, "Grilled Ribeye Steak", 1150, R.drawable.grilled_ribeye_steak));
        foodList.add(new FoodItem(6, "Paratha Roll", 250, R.drawable.paratharoll));
        foodList.add(new FoodItem(7, "Burger Deal 1", 900, R.drawable.burgerdeal));
        foodList.add(new FoodItem(8, "Burger Deal 2", 1200, R.drawable.burgerdeal2));

        FoodAdapter adapter = new FoodAdapter(this, foodList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            FoodItem selectedItem = foodList.get(position);
            cartList.add(selectedItem);
        });

        btnViewCart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);
        });

        Toolbar toolbar = findViewById(R.id.mainToolbar);
        setSupportActionBar(toolbar);

//        if(dbHelper != null) {
//            SQLiteDatabase db = dbHelper.getWritableDatabase();
//            db.execSQL("DELETE FROM Cart");
//        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);

        MenuItem item = menu.findItem(R.id.menu_logout);
        item.setActionView(R.layout.menu_item_logout);

        View actionView = item.getActionView();
        actionView.setOnClickListener(v -> {
            onOptionsItemSelected(item);
        });

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_logout) {
            new AlertDialog.Builder(this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
                        preferences.edit().clear().apply();
                        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        }
        return false;
    }
}