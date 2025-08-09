package com.example.foodorderingapp;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CartAdapter extends ArrayAdapter<CartItem> {

    private Context context;
    private List<CartItem> cartItemList;
    private DatabaseHelper dbHelper;

    public CartAdapter(Context context, List<CartItem> cartItemList) {
        super(context, 0, cartItemList);
        this.context = context;
        this.cartItemList = cartItemList;
        dbHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.cart_item, parent, false);
        }

        CartItem item = cartItemList.get(position);

        TextView nameText = convertView.findViewById(R.id.textCartFoodName);
        TextView quantityText = convertView.findViewById(R.id.textCartQuantity);
        TextView priceText = convertView.findViewById(R.id.textCartPrice);
        ImageView imageView = convertView.findViewById(R.id.imageCartFood);
        ImageButton deleteButton = convertView.findViewById(R.id.btnDelete);

        nameText.setText(item.getName());
        quantityText.setText("Qty: " + item.getQuantity());
        priceText.setText("Rs." + (int)(item.getPrice() * item.getQuantity()));
        imageView.setImageResource(item.getImageResId());

        deleteButton.setOnClickListener(v -> {
            dbHelper.removeFromCart(item.getId());

            cartItemList.remove(position);
            notifyDataSetChanged();

            if (context instanceof CartActivity) {
                ((CartActivity) context).refreshCart();
            }
        });

        return convertView;
    }
}
