package com.example.aboutme;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        // Forzar orientación portrait (redundante si ya está en Manifest, pero por seguridad)
        setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // Referencias a botones
        Button btnLinkedIn = findViewById(R.id.btnLinkedIn);
        Button btnWhatsApp = findViewById(R.id.btnWhatsApp);
        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnBack = findViewById(R.id.btnBack);

        // LinkedIn - Intent Implícito
        btnLinkedIn.setOnClickListener(v -> {
            String linkedinUrl = "https://www.linkedin.com/in/";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(linkedinUrl));
            startActivity(intent);
        });

        // WhatsApp - Intent Implícito
        btnWhatsApp.setOnClickListener(v -> {
            String phoneNumber = "+56993336615";
            String url = "https://wa.me/" + phoneNumber.replace("+", "");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        //Email - Intent Implícito
        btnEmail.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:")); // Solo apps de email
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"shingiru555@gmail.com"});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Contacto desde App About Me");
            emailIntent.putExtra(Intent.EXTRA_TEXT, "Hola, me contacté desde tu aplicación Android.");

            try {
                startActivity(Intent.createChooser(emailIntent, "Enviar email con..."));
            } catch (Exception e) {
                Toast.makeText(this, "No hay aplicación de email instalada", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón Volver
        btnBack.setOnClickListener(v -> finish());
    }
}