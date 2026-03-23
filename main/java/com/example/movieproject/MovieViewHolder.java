package com.example.movieproject;


import static java.lang.Math.abs;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MovieViewHolder extends RecyclerView.ViewHolder {

    private ImageView imagePosterResource;
    private TextView textTitle;
    private TextView textYear;
    private TextView textGenre;

    public MovieViewHolder(View itemView) {
        super(itemView);
        //assign from the parent of itemView ids of the following below.
        imagePosterResource = itemView.findViewById(R.id.imagePosterResource);
        textTitle = itemView.findViewById(R.id.textTitle);
        textYear = itemView.findViewById(R.id.textYear);
        textGenre = itemView.findViewById(R.id.textGenre);
    }

    //bind all the values to the empty placeholder views
    public void bind(Movie movie) {
        if (movie.getTitle() == null || movie.getTitle().isEmpty()) {
            textTitle.setText("Unknown Title");
        } else {
            textTitle.setText(movie.getTitle());
        }

        if (movie.getGenre() == null || movie.getGenre().isEmpty()) {
            textGenre.setText("Unknown Genre");
        } else {
            textGenre.setText(movie.getGenre());
        }

        if (movie.getYear() != 0) {
            textYear.setText(String.valueOf(abs(movie.getYear())));
        } else {
            textYear.setText("Unknown Year");
        }
        //find image from drawable based on name in Json
        int resId = itemView.getContext().getResources().getIdentifier(movie.getPosterResource(), "drawable", itemView.getContext().getPackageName()
        );
        //if it is an actual image show it, otherwise result to the fallback a black image
        if (resId != 0) {
            imagePosterResource.setImageResource(resId);
        } else {
            imagePosterResource.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }
}
