package com.wanderlust.customadapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.wanderlust.customadapter.model.Game;

import java.util.List;

public class GameAdapter extends ArrayAdapter<Game> {
    Context context;
    List<Game> gameList;

    public GameAdapter(Context context, List<Game> gameList) {
        super(context, R.layout.my_list_view_item, gameList);
        this.context = context;
        this.gameList = gameList;
    }

    static class ViewHolder {
        ImageView img;
        TextView title;
        TextView publisher;
    }

    @Override
    public int getCount() {
        return gameList.size();
    }

    @Override
    public Game getItem(int position) {
        return gameList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        Game game = getItem(position);

        if (convertView == null) {
            // If there's no view ro re-use, inflate a brand new one
            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());

            // convertView: is a recycled View that you can reuse to improve the performance of the list
            convertView = inflater.inflate(R.layout.my_list_view_item, parent, false);

            // Link the variables to the XML IDs ONCE
            viewHolder.img = convertView.findViewById(R.id.img_game_cover);
            viewHolder.title = convertView.findViewById(R.id.txt_game_title);
            viewHolder.publisher = convertView.findViewById(R.id.txt_game_publisher);

            // Store the holder within the view
            convertView.setTag(viewHolder);
        } else {
            // View is being recycled, retrieve the viewHolder object from tag
            viewHolder = (ViewHolder) convertView.getTag();
        }

        // Populate the data
        if (game != null) {
            viewHolder.img.setImageResource(game.getImgResource());
            viewHolder.title.setText(game.getTitle());
            viewHolder.publisher.setText(game.getPublisher());
        }

        return convertView;
    }
}
