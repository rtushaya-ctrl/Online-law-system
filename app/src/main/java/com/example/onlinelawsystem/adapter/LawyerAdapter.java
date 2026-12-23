package com.example.onlinelawsystem.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinelawsystem.R;
import com.example.onlinelawsystem.model.Lawyer;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class LawyerAdapter extends RecyclerView.Adapter<LawyerAdapter.LawyerViewHolder> {

    public interface OnLawyerClickListener {
        void onConsultClick(Lawyer lawyer);
    }

    private List<Lawyer> lawyerList;
    private final OnLawyerClickListener listener;

    public LawyerAdapter(List<Lawyer> lawyerList, OnLawyerClickListener listener) {
        this.lawyerList = lawyerList;
        this.listener = listener;
    }

    public void updateList(List<Lawyer> newList) {
        this.lawyerList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LawyerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lawyer_card, parent, false);
        return new LawyerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LawyerViewHolder holder, int position) {
        Lawyer lawyer = lawyerList.get(position);
        holder.tvName.setText(lawyer.getName());
        holder.tvSpecialization.setText(lawyer.getSpecialization());
        holder.tvLocation.setText("📍 " + lawyer.getLocation());
        holder.tvRating.setText("★ " + lawyer.getRating());
        holder.tvBio.setText(lawyer.getBio());
        holder.tvExperience.setText(lawyer.getExperienceYears() + " yrs exp");
        holder.tvFee.setText("₹ " + (int) lawyer.getConsultationFee() + " / consult");

        holder.btnConsult.setOnClickListener(v -> {
            if (listener != null) {
                listener.onConsultClick(lawyer);
            }
        });
    }

    @Override
    public int getItemCount() {
        return lawyerList.size();
    }

    static class LawyerViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvSpecialization, tvLocation, tvRating, tvBio, tvExperience, tvFee;
        MaterialButton btnConsult;

        public LawyerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_lawyer_name);
            tvSpecialization = itemView.findViewById(R.id.tv_lawyer_specialization);
            tvLocation = itemView.findViewById(R.id.tv_lawyer_location);
            tvRating = itemView.findViewById(R.id.tv_lawyer_rating);
            tvBio = itemView.findViewById(R.id.tv_lawyer_bio);
            tvExperience = itemView.findViewById(R.id.tv_lawyer_experience);
            tvFee = itemView.findViewById(R.id.tv_lawyer_fee);
            btnConsult = itemView.findViewById(R.id.btn_consult);
        }
    }
}
