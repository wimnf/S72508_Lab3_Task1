package com.example.s72508_lab3_task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler; // Import for delayed Toast
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // Method linked to the XML button (btnHello)
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name",
                    Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // Method for the new "Clear" button (btnClear)
    // Linked via android:onClick="clearText" in XML
    public void clearText(View view) {
        // i. Clear edtname
        edtName.setText("");

        // ii. Clear txtResult
        txtResult.setText("");

        // iii. Called Toast with message "Cleared" in 2 seconds
        // Using a Handler to delay the Toast by 2000 milliseconds (2 seconds)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}