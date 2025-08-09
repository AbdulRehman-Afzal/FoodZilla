package com.example.foodorderingapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;


import java.util.List;

public class FoodAdapter extends ArrayAdapter<FoodItem> {

    private Context context;
    private List<FoodItem> foodList;

    public FoodAdapter(Context context, List<FoodItem> foodList) {
        super(context, 0, foodList);
        this.context = context;
        this.foodList = foodList;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        FoodItem food = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.food_item, parent, false);
        }

        // Views
        ImageView imageFood = convertView.findViewById(R.id.imageFood);
        TextView textName = convertView.findViewById(R.id.textName);
        TextView textPrice = convertView.findViewById(R.id.textPrice);
        TextView textQuantity = convertView.findViewById(R.id.textQuantity);
        ImageButton buttonPlus = convertView.findViewById(R.id.buttonPlus);
        ImageButton buttonMinus = convertView.findViewById(R.id.buttonMinus);
        CardView cardView = convertView.findViewById(R.id.cardView);


        imageFood.setImageResource(food.getImageResId());
        textName.setText(food.getName());
        textPrice.setText("Rs." + food.getPrice());
        textQuantity.setText(String.valueOf(food.getQuantity()));


        if (food.isSelected()) {
            cardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.selectedItem));
        } else {
            cardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.white));
        }


        buttonPlus.setOnClickListener(v -> {
            int quantity = food.getQuantity() + 1;
            food.setQuantity(food.getQuantity() + 1);
            textQuantity.setText(String.valueOf(food.getQuantity()));

            DatabaseHelper dbHelper = new DatabaseHelper(context);
            dbHelper.addToCart(food.getId(), food.getName(), food.getPrice(), 1, food.getImageResId());
        });

        buttonMinus.setOnClickListener(v -> {
            if (food.getQuantity() >= 1) {
                food.setQuantity(food.getQuantity() - 1);
                textQuantity.setText(String.valueOf(food.getQuantity()));
            }
        });

        cardView.setOnClickListener(v -> {
            food.setSelected(!food.isSelected()); 
            notifyDataSetChanged();
        });

        return convertView;
    }
}
