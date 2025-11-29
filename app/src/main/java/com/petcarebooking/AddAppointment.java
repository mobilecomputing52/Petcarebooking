package com.petcarebooking;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class AddAppointment extends AppCompatActivity {

    EditText etService, etDay, etTime;
    DatabaseReference dbRef;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_appointment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        etService = findViewById(R.id.etService);
        etDay = findViewById(R.id.etDay);
        etTime = findViewById(R.id.etTime);
        auth = FirebaseAuth.getInstance();

        dbRef = FirebaseDatabase.getInstance().getReference("appointments");

    }

    public void add(View view) {
        String service = etService.getText().toString().trim();
        String day = etDay.getText().toString().trim();
        String time = etTime.getText().toString().trim();

        if (service.isEmpty() || day.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        HashMap<String, String> map = new HashMap<>();
        map.put("service", service);
        map.put("day", day);
        map.put("time", time);
        map.put("stu", "pending");
        map.put("uid", auth.getUid());
        map.put("booked","user name");
        dbRef.push().setValue(map);
        this.finish();
    }
}