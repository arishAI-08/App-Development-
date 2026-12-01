package com.example.myapplication;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class CustomListAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] itemName;
    private final int[] imgId;
    private final String[] itemDescription;

    public CustomListAdapter(Activity context, int[] imgId, String[] itemName, String[] itemDescription) {
        super(context, R.layout.item_custom_list, itemName);
        this.context = context;
        this.imgId = imgId;
        this.itemName = itemName;
        this.itemDescription = itemDescription;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItemView = convertView;
        if (listItemView == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            listItemView = inflater.inflate(R.layout.item_custom_list, parent, false);
        }

        ImageView imageView = listItemView.findViewById(R.id.icon);
        TextView itemTitle = listItemView.findViewById(R.id.item);
        TextView descTextView = listItemView.findViewById(R.id.itemDesc);

        imageView.setImageResource(imgId[position]);
        itemTitle.setText(itemName[position]);
        descTextView.setText(itemDescription[position]);

        return listItemView;
    }
}
