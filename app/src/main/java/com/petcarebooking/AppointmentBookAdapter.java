package com.petcarebooking;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;

import java.util.List;

public class AppointmentBookAdapter extends RecyclerView.Adapter<AppointmentBookAdapter.Holder> {

    private List<Appointment> list;
    private DatabaseReference usersRef;

    public AppointmentBookAdapter(List<Appointment> list) {
        this.list = list;

    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_appointment_booking, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Appointment a = list.get(position);

        holder.tvService.setText("Service: " + a.getService());
        holder.tvDay.setText("Day: " + a.getDay());
        holder.tvTime.setText("Time: " + a.getTime());

        holder.tvStatus.setText("Status: " + a.getStu());

        holder.tvUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(v.getContext(), reserves.class);
                i.putExtra("id", a.getId());
                v.getContext().startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class Holder extends RecyclerView.ViewHolder {
        TextView tvService, tvDay, tvTime, tvStatus, tvUser;

        public Holder(@NonNull View itemView) {
            super(itemView);
            tvService = itemView.findViewById(R.id.textView3);
            tvDay = itemView.findViewById(R.id.textView4);
            tvTime = itemView.findViewById(R.id.textView5);
            tvStatus = itemView.findViewById(R.id.textView6);
            tvUser = itemView.findViewById(R.id.textView7);
        }
    }
}

