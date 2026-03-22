package com.example.helloworld;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private int counter = 0;
    private TextView textCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // lie le XML au code

        // Lier des composants XML avec le code Java
        textCounter = findViewById(R.id.TextCounter);
        Button toastButton = findViewById(R.id.ToastButton);
        Button incrementButton = findViewById(R.id.IncrementButton);

        // Lorsque l'utilisateur clique sur "Afficher un message"
        toastButton.setOnClickListener(v -> {
            Toast.makeText(this, "Bienvenue sur android !", Toast.LENGTH_SHORT).show();
        });

        // Lorsque le user clique sur "Incrémenter le compteur"
        incrementButton.setOnClickListener(v -> {
            counter++;
            textCounter.setText(String.valueOf(counter)); // afficher la nouvelle valeur
        });
    }
}