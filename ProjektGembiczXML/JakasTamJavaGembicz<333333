package com.example.projekt3;

import android.os.Bundle;
import android.graphics.Color;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView tvText, tvOpacity;
    Button btnChangeText, btnChangeColor, btnChangeBg;
    Switch switchNight;
    SeekBar seekBarOpacity;
    LinearLayout rootLayout, cardLayout;
    int textColor = 0;
    int bg = 0;
    int[] colors = {
            Color.BLACK, Color.RED, Color.BLUE, Color.GREEN
    };
    int[] backgrounds = {
            R.drawable.tlo1, R.drawable.tlo2, R.drawable.tlo3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvText = findViewById(R.id.tvText);
        tvOpacity = findViewById(R.id.tvOpacity);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnChangeColor = findViewById(R.id.btnChangeColor);
        btnChangeBg = findViewById(R.id.btnChangeBg);
        switchNight = findViewById(R.id.switchNight);
        seekBarOpacity = findViewById(R.id.seekBarOpacity);
        rootLayout = findViewById(R.id.rootLayout);
        cardLayout = findViewById(R.id.cardLayout);

        btnChangeText.setOnClickListener(v -> {
            tvText.setText("Nowy tekst!");
        });

        btnChangeColor.setOnClickListener(v -> {
            textColor++;

            if (textColor == colors.length) {
                textColor = 0;
            }
            tvText.setTextColor(colors[textColor]);
        });

        btnChangeBg.setOnClickListener(v -> {
            bg++;

            if (bg == backgrounds.length) {
                bg = 0;
            }
            rootLayout.setBackgroundResource(backgrounds[bg]);
        });

        switchNight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cardLayout.setBackgroundColor(Color.DKGRAY);
                tvText.setTextColor(Color.WHITE);
                tvOpacity.setTextColor(Color.WHITE);
            } else {
                cardLayout.setBackgroundColor(Color.WHITE);
                tvText.setTextColor(colors[textColor]);
                tvOpacity.setTextColor(Color.BLACK);
            }
        });

        seekBarOpacity.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                        tvText.setAlpha(progress / 100f);
                        tvOpacity.setText("Przezroczystość tekstu: " + progress + "%");
                    }
                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }
                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                });
    }
}
