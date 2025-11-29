package com.petcarebooking;

import android.os.Bundle;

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

public class reserve extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Appointment> list = new ArrayList<>();
    AppointmentBookAdapter adapter;

    DatabaseReference appointmentsRef;
    FirebaseAuth auth ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserve);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView = findViewById(R.id.rec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AppointmentBookAdapter(list);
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
                    //list.add(a);
                    if (a.getStu().equals("pending")) {
                        list.add(a);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });
    }
}