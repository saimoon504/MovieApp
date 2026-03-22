package com.example.movieapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// This is the main screen of the app
public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MovieAdapter adapter;
    private TextView textError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect the views
        recyclerView = findViewById(R.id.recyclerView);
        textError = findViewById(R.id.textError);

        // Set up the RecyclerView
        setupRecyclerView();

        // Load the movies from JSON
        loadMovieData();
    }

    // Sets up the RecyclerView with a layout manager
    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    // Loads movies from the JSON file and shows them
    private void loadMovieData() {
        try {
            List<Movie> movies = JsonUtils.loadMoviesFromJson(this);

            if (movies.isEmpty()) {
                showError("No movies found.");
            } else {
                adapter = new MovieAdapter(movies);
                recyclerView.setAdapter(adapter);
            }

        } catch (Exception e) {
            showError("Failed to load movies: " + e.getMessage());
        }
    }

    // Shows an error message on screen
    private void showError(String message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
    }
}