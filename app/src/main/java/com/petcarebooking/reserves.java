package com.petcarebooking;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class reserves extends AppCompatActivity {

    EditText etFullName;
    Button btnConfirm;

    DatabaseReference appointmentsRef;
    String appointmentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserves);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etFullName = findViewById(R.id.etFullName);
        btnConfirm = findViewById(R.id.btnConfirm);

        appointmentId = getIntent().getStringExtra("id");

        appointmentsRef = FirebaseDatabase.getInstance()
                .getReference("appointments");

        btnConfirm.setOnClickListener(v -> confirmBooking());
    }

    private void confirmBooking() {
        String name = etFullName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Enter full name", Toast.LENGTH_SHORT).show();
            return;
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("stu", "active");
        map.put("booked", name);

        appointmentsRef.child(appointmentId)
                .updateChildren(map)
                .addOnSuccessListener(a -> {
                    Toast.makeText(this, "Appointment booked!", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error booking", Toast.LENGTH_SHORT).show()
                );
    }
}