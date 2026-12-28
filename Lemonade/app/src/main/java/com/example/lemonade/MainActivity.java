package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageButton lemonImage;
    TextView instructionText;

    int stage = 1;
    int squeezeCount = 0;

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);

        if (savedInstanceState != null) {
            stage = savedInstanceState.getInt("stage", 1);
            squeezeCount = savedInstanceState.getInt("squeezeCount", 0);
        }

        updateScreen();

        lemonImage.setOnClickListener(v -> {

            if (stage == 1) {
                stage = 2;
                squeezeCount = random.nextInt(3) + 2;

            } else if (stage == 2) {
                squeezeCount--;

                if (squeezeCount == 0) {
                    stage = 3;
                }

            } else if (stage == 3) {
                stage = 4;

            } else if (stage == 4) {
                stage = 1;
            }

            updateScreen();
        });
    }

    private void updateScreen() {

        switch (stage) {

            case 1:
                lemonImage.setImageResource(R.drawable.lemon_tree);
                instructionText.setText("Tap the lemon tree to select a lemon");
                lemonImage.setContentDescription("Lemon tree");
                break;

            case 2:
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                instructionText.setText("Keep tapping the lemon to squeeze it");
                lemonImage.setContentDescription("Lemon");
                break;

            case 3:
                lemonImage.setImageResource(R.drawable.lemon_drink);
                instructionText.setText("Tap the lemonade to drink it");
                lemonImage.setContentDescription("Glass of lemonade");
                break;

            case 4:
                lemonImage.setImageResource(R.drawable.lemon_restart);
                instructionText.setText("Tap the empty glass to start again");
                lemonImage.setContentDescription("Empty glass");
                break;
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("stage", stage);
        outState.putInt("squeezeCount", squeezeCount);
        super.onSaveInstanceState(outState);
    }
}
