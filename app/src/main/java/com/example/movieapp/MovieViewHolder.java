package com.example.movieapp;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

// This class represents one single movie item in the list
public class MovieViewHolder extends RecyclerView.ViewHolder {

    TextView titleText;
    TextView yearText;
    TextView genreText;

    public MovieViewHolder(View itemView) {
        super(itemView);

        // Connect the TextViews to the layout
        titleText = itemView.findViewById(R.id.textTitle);
        yearText = itemView.findViewById(R.id.textYear);
        genreText = itemView.findViewById(R.id.textGenre);
    }

    // Fill this card with movie data
    public void bind(Movie movie) {
        titleText.setText(movie.getTitle());

        // Show "Unknown Year" if year is missing
        if (movie.getYear() != null) {
            yearText.setText("Year: " + movie.getYear());
        } else {
            yearText.setText("Year: Unknown");
        }

        genreText.setText("Genre: " + movie.getGenre());
    }
}