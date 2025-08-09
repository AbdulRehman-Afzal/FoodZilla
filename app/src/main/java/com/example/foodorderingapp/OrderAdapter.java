package com.example.foodorderingapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class OrderAdapter extends BaseAdapter {

    private Context context;
    private List<Order> orderList;
    private DatabaseHelper dbHelper;

    public OrderAdapter(Context context, List<Order> orderList, DatabaseHelper dbHelper) {
        this.context = context;
        this.orderList = orderList;
        this.dbHelper = dbHelper;
    }

    @Override
    public int getCount() {
        return orderList.size();
    }

    @Override
    public Object getItem(int position) {
        return orderList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return orderList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.order_row, parent, false);

        TextView txtOrderId = view.findViewById(R.id.txtOrderId);
        TextView txtUserEmail = view.findViewById(R.id.txtUserEmail);
        TextView txtOrderItems = view.findViewById(R.id.txtOrderItems);
        TextView txtOrderTotal = view.findViewById(R.id.txtOrderTotal);
        Button btnConfirm = view.findViewById(R.id.btnConfirm);
        Button btnDelete = view.findViewById(R.id.btnDelete);

        Order order = orderList.get(position);

        txtOrderId.setText("Order ID: " + order.getId());
        txtUserEmail.setText("User Email: " + order.getUserEmail());
        txtOrderItems.setText("Items: " + order.getItems());
        txtOrderTotal.setText("Total: Rs." + order.getTotal());

        btnConfirm.setOnClickListener(v -> {
            dbHelper.confirmOrder(order.getId());
            Toast.makeText(context, "Order Confirmed", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            dbHelper.deleteOrder(order.getId());
            orderList.remove(position);
            notifyDataSetChanged();
            Toast.makeText(context, "Order Deleted", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
