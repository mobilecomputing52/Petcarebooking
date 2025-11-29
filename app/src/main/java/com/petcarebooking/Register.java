package com.petcarebooking;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class Register extends AppCompatActivity {

    EditText FName , mail , password;
    FirebaseAuth auth;
    DatabaseReference mData;
    Activity activity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        FName               = findViewById(R.id.name);
        mail                = findViewById(R.id.Mail);
        password            = findViewById(R.id.editText2);

        auth                = FirebaseAuth.getInstance();
        activity            = this;


    }

    public void Reg(View view) {

        if (!mail.getText().toString().isEmpty() && !password.getText().toString().isEmpty()) {
            Toast.makeText(this, "Loading .. ", Toast.LENGTH_SHORT).show();

            auth.createUserWithEmailAndPassword(mail.getText().toString(), password.getText().toString())
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {

                            if (task.isSuccessful()) {

                                mData = FirebaseDatabase.getInstance().getReference()
                                        .child("Users").child(task.getResult().getUser().getUid());

                                HashMap<String, String> map = new HashMap<>();
                                map.put("FName", FName.getText().toString());
                                map.put("Mail", mail.getText().toString());
                                mData.setValue(map);
                                Toast.makeText(Register.this, "create account successfully", Toast.LENGTH_SHORT).show();

                                startActivity(new Intent(getApplicationContext(), Login.class));

                            } else {
                                mail.setError("حدث خطأ ");

                            }
                        }
                    }).addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(Register.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        }else {

            password.setError("error");

        }
    }
}