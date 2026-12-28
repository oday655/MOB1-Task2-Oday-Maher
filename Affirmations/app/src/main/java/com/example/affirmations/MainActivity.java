package com.example.affirmations;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    int[] images = {
            R.drawable.affirmation_1,
            R.drawable.affirmation_2,
            R.drawable.affirmation_3,
            R.drawable.affirmation_4,
            R.drawable.affirmation_5,
            R.drawable.affirmation_6
    };

    String[] texts = {
            "I am strong.",
            "I believe in myself.",
            "Each day is a new opportunity.",
            "I am capable of achieving my goals.",
            "I choose happiness.",
            "I never give up."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.main);

        int padding = recyclerView.getPaddingLeft();

        ViewCompat.setOnApplyWindowInsetsListener(
                recyclerView, (v, insets) -> {

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            bars.left + padding,
                            bars.top + padding,
                            bars.right + padding,
                            bars.bottom + padding);

                    return insets;
                });

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerView.setAdapter(new AffirmationAdapter());
    }

    class AffirmationAdapter
            extends RecyclerView.Adapter<AffirmationAdapter.ViewHolder> {

        class ViewHolder extends RecyclerView.ViewHolder {

            ImageView image;
            TextView text;

            ViewHolder(View itemView) {
                super(itemView);

                image = itemView.findViewById(
                        R.id.affirmationImage);

                text = itemView.findViewById(
                        R.id.affirmationText);
            }
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_affirmation, parent, false);

            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                @NonNull ViewHolder holder, int position) {

            holder.image.setImageResource(images[position]);
            holder.text.setText(texts[position]);
        }

        @Override
        public int getItemCount() {
            return texts.length;
        }
    }
}
