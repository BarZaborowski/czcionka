package com.example.wasnoczcionki;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button przycisk;
    SeekBar suwak;
    TextView cytat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            przycisk = findViewById(R.id.guzik);
            suwak = findViewById(R.id.suwak);
            cytat = findViewById(R.id.cytat);

            String[] jezyki = {"Dzień Dobry", "Good Morning", "Buenos Dias"};



            suwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    cytat.setTextSize(suwak.getProgress());
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            });

            przycisk.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String cytacik = cytat.getText().toString();
                    if(cytacik.equals(jezyki[0]))
                    {
                        cytat.setText(jezyki[1]);
                    }
                    if(cytacik.equals(jezyki[1]))
                    {
                        cytat.setText(jezyki[2]);
                    }
                    if(cytacik.equals(jezyki[2]))
                    {
                        cytat.setText(jezyki[0]);
                    }
                }
            });


            return insets;
        });
    }
}