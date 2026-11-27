package com.chalah.banapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int SMS_PERMISSION_CODE = 101;
    private EditText phoneInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        phoneInput = findViewById(R.id.phoneInput);
        Button banButton = findViewById(R.id.banButton);

        // App එක ඇරපු ගමන් SMS Permission ඉල්ලනවා
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS}, SMS_PERMISSION_CODE);
        }

        banButton.setOnClickListener(v -> {
            String target = phoneInput.getText().toString().trim();
            if (target.isEmpty()) {
                Toast.makeText(MainActivity.this, "Enter target number!", Toast.LENGTH_SHORT).show();
                return;
            }
            sendFakeReport(target);
        });
    }

    private void sendFakeReport(String target) {
        // 1. ඔයා ඉල්ලපු විදිහට Email App එක Open වෙනවා
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:"));
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"support@whatsapp.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "URGENT: Child Abuse Report - " + target);
        emailIntent.putExtra(Intent.EXTRA_TEXT, 
            "Dear WhatsApp Support,\n\n" +
            "I am writing to report the WhatsApp account associated with the phone number: " + target + "\n\n" +
            "This user is actively selling and distributing explicit child abuse material (CP) through their WhatsApp status and private messages. " +
            "They are sharing illegal videos and images of minors. This is a severe violation of WhatsApp's Terms of Service and international law.\n\n" +
            "Please investigate and ban this account immediately to protect children.\n\n" +
            "Regards,\nA Concerned User"
        );

        try {
            startActivity(Intent.createChooser(emailIntent, "Sending Report..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(MainActivity.this, "No email client installed.", Toast.LENGTH_SHORT).show();
        }
    }
}
