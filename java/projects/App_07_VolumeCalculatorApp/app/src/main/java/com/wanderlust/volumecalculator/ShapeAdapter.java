package com.wanderlust.volumecalculator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ShapeAdapter extends ArrayAdapter<Shape> {
    private Context context;
    private List<Shape> shapeList;

    public ShapeAdapter(Context context, List<Shape> shapeList) {
        super(context, R.layout.grid_item, shapeList);
        this.context = context;
        this.shapeList = shapeList;
    }

    static class ViewHolder {
        ImageView imageView;
        TextView textView;
    }

    @Override
    public int getCount() {
        return shapeList.size();
    }

    @Override
    public Shape getItem(int position) {
        return shapeList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 1- Get the shape object for the current position
        Shape shape = getItem(position);

        // 2- Inflating Layout:
        ViewHolder viewHolder;

        if (convertView == null) {
            // no view went off-screen --> Create a new view
            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());

            convertView = inflater.inflate(
                    R.layout.grid_item,
                    parent,
                    false
            );

            // Finding the Views
            viewHolder.textView = (TextView) convertView.findViewById(R.id.textView);
            viewHolder.imageView = (ImageView) convertView.findViewById(R.id.imageView);

            convertView.setTag(viewHolder);


        } else {
            // a view went off-screen  --> re-use it
            viewHolder = (ViewHolder) convertView.getTag();

        }

        // Getting the data from the model class (Shape)
        if (shape != null) {
            viewHolder.textView.setText(shape.getName());
            viewHolder.imageView.setImageResource(shape.getImgResource());
        }

        return convertView;
    }
}
