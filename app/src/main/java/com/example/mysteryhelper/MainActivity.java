package com.example.mysteryhelper;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysteryhelper.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private String[] plotFragments;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        plotFragments = getResources().getStringArray(R.array.plotFragments);

        binding.button.setOnClickListener(v -> 
                randPlot());
    }
    private void randPlot() {
        int randInd = (int) (Math.random() * plotFragments.length);
        binding.textView.setText(plotFragments[randInd]);
    }
}
