package com.wanderlust.planetsapp;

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

public class PlanetAdapter extends ArrayAdapter<Planet> {
    List<Planet> planets;
    Context context;

    public PlanetAdapter(Context context, List<Planet> planets) {
        super(context, R.layout.planet_item, planets);
        this.context = context;
        this.planets = planets;
    }

    static class ViewHolder {
        TextView name;
        TextView countMoons;
        ImageView image;
    }

    @Override
    public int getCount() {
        return planets.size();
    }

    @Override
    public Planet getItem(int position) {
        return planets.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder viewHolder;
        Planet planet = getItem(position);

        if (convertView == null) {
            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.planet_item, parent, false);

            viewHolder.image = convertView.findViewById(R.id.planet_image);
            viewHolder.name = convertView.findViewById(R.id.planet_name);
            viewHolder.countMoons = convertView.findViewById(R.id.moon_count_text);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        if (planet != null) {
            viewHolder.image.setImageResource(planet.getImage());
            viewHolder.name.setText(planet.getName());
            viewHolder.countMoons.setText(planet.getCountMoons());
        }

        return convertView;
    }
}
