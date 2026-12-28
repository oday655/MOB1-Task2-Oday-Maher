package com.example.courseslist;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    String[] names = {
            "Architecture", "Automotive",
            "Biology", "Crafts",
            "Business", "Culinary",
            "Design", "Ecology",
            "Engineering", "Fashion",
            "Finance", "Film",
            "Gaming", "Geology"
    };

    int[] counts = {
            58, 30, 90, 121, 78, 118, 423,
            28, 67, 92, 100, 165, 37, 290
    };

    int[] images = {
            R.drawable.course_1,
            R.drawable.course_2,
            R.drawable.course_3,
            R.drawable.course_4,
            R.drawable.course_5,
            R.drawable.course_6,
            R.drawable.course_7,
            R.drawable.course_8,
            R.drawable.course_9,
            R.drawable.course_10,
            R.drawable.course_11,
            R.drawable.course_12,
            R.drawable.course_13,
            R.drawable.course_14
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });

        RecyclerView recyclerView =
                findViewById(R.id.coursesRecycler);

        recyclerView.setLayoutManager(
                new GridLayoutManager(this, 2));

        recyclerView.setAdapter(new CourseAdapter());
    }

    class CourseAdapter
            extends RecyclerView.Adapter<CourseAdapter.ViewHolder> {

        class ViewHolder extends RecyclerView.ViewHolder {

            ImageView image;
            TextView name;
            TextView count;

            ViewHolder(View itemView) {
                super(itemView);

                image = itemView.findViewById(R.id.courseImage);
                name = itemView.findViewById(R.id.courseName);
                count = itemView.findViewById(R.id.courseCount);
            }
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_course, parent, false);

            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                @NonNull ViewHolder holder, int position) {

            holder.image.setImageResource(images[position]);
            holder.name.setText(names[position]);
            holder.count.setText(String.valueOf(counts[position]));
        }

        @Override
        public int getItemCount() {
            return names.length;
        }
    }
}
