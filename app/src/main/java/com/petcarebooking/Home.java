package com.petcarebooking;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Appointment> list = new ArrayList<>();
    AppointmentAdapter adapter;

    DatabaseReference appointmentsRef;
    FirebaseAuth auth ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.rec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AppointmentAdapter(list);
        recyclerView.setAdapter(adapter);
        auth = FirebaseAuth.getInstance();

        appointmentsRef = FirebaseDatabase.getInstance().getReference("appointments");

        loadAppointments();

    }

    private void loadAppointments() {
        appointmentsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    Appointment a = new Appointment();
                    a.setTime(child.child("time").getValue(String.class));
                    a.setDay(child.child("day").getValue(String.class));
                    a.setService(child.child("service").getValue(String.class));
                    a.setStu(child.child("stu").getValue(String.class));
                    a.setUid(child.child("uid").getValue(String.class));
                    a.setBookedTo(child.child("booked").getValue(String.class));
                    a.setId(child.getKey());

                    if (auth.getUid().equals(a.getUid())) {
                        list.add(a);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });
    }

    public void Add(View view) {
        startActivity(new Intent(this,AddAppointment.class));
    }
}