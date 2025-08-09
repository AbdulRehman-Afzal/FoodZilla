package com.example.foodorderingapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AdminOrdersActivity extends AppCompatActivity {
    ListView listView;
    DatabaseHelper dbHelper;
    ArrayList<Order> orderList;
    OrderAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_orders);

        listView = findViewById(R.id.orderListView);
        dbHelper = new DatabaseHelper(this);

        orderList = new ArrayList<>(dbHelper.getAllOrders());
        adapter = new OrderAdapter(this, orderList, dbHelper);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        orderList.clear();
        orderList.addAll(dbHelper.getAllOrders());
        adapter.notifyDataSetChanged();
    }
}