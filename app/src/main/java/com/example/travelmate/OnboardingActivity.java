package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    private int currentPage = 0;

    private final int[] images = {
            R.drawable.onboard1,
            R.drawable.onboard2,
            R.drawable.onboard3
    };

    private final int[] titles = {
            R.string.onboarding1_title,
            R.string.onboarding2_title,
            R.string.onboarding3_title
    };

    private final int[] descriptions = {
            R.string.onboarding1_desc,
            R.string.onboarding2_desc,
            R.string.onboarding3_desc
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        // Local variables instead of fields
        ImageView onboardingImage = findViewById(R.id.onboardingImage);
        TextView titleText = findViewById(R.id.titleText);
        TextView descText = findViewById(R.id.descText);
        Button btnContinue = findViewById(R.id.btnContinue);
        Button btnSkip = findViewById(R.id.btnSkip);
        View dot1 = findViewById(R.id.dot1);
        View dot2 = findViewById(R.id.dot2);
        View dot3 = findViewById(R.id.dot3);

        // Update screen function
        Runnable updateOnboardingScreen = () -> {
            onboardingImage.setImageResource(images[currentPage]);
            titleText.setText(titles[currentPage]);
            descText.setText(descriptions[currentPage]);

            dot1.setBackgroundResource(currentPage == 0 ? R.drawable.dot_active : R.drawable.dot_inactive);
            dot2.setBackgroundResource(currentPage == 1 ? R.drawable.dot_active : R.drawable.dot_inactive);
            dot3.setBackgroundResource(currentPage == 2 ? R.drawable.dot_active : R.drawable.dot_inactive);
        };

        // Initial screen
        updateOnboardingScreen.run();

        // Continue button
        btnContinue.setOnClickListener(v -> {
            if (currentPage < 2) {
                currentPage++;
                updateOnboardingScreen.run();
            } else {
                goToMainActivity();
            }
        });

        // Skip button
        btnSkip.setOnClickListener(v -> goToMainActivity());
    }

    private void goToMainActivity() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
