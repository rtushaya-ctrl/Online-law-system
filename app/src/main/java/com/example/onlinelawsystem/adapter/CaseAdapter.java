package com.example.onlinelawsystem.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinelawsystem.R;
import com.example.onlinelawsystem.model.CaseRequest;

import java.util.List;

public class CaseAdapter extends RecyclerView.Adapter<CaseAdapter.CaseViewHolder> {

    private final List<CaseRequest> caseList;

    public CaseAdapter(List<CaseRequest> caseList) {
        this.caseList = caseList;
    }

    @NonNull
    @Override
    public CaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_case_card, parent, false);
        return new CaseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CaseViewHolder holder, int position) {
        CaseRequest caseReq = caseList.get(position);
        holder.tvId.setText("#" + caseReq.getId());
        holder.tvCategory.setText(caseReq.getCategory());
        holder.tvStatus.setText(caseReq.getStatus());
        holder.tvTitle.setText(caseReq.getTitle());
        holder.tvDesc.setText(caseReq.getDescription());
        holder.tvLawyer.setText("Assigned: " + caseReq.getAssignedLawyer());
        holder.tvDate.setText(caseReq.getDate());
    }

    @Override
    public int getItemCount() {
        return caseList.size();
    }

    static class CaseViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvCategory, tvStatus, tvTitle, tvDesc, tvLawyer, tvDate;

        public CaseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tv_case_id);
            tvCategory = itemView.findViewById(R.id.tv_case_category);
            tvStatus = itemView.findViewById(R.id.tv_case_status);
            tvTitle = itemView.findViewById(R.id.tv_case_title);
            tvDesc = itemView.findViewById(R.id.tv_case_desc);
            tvLawyer = itemView.findViewById(R.id.tv_case_lawyer);
            tvDate = itemView.findViewById(R.id.tv_case_date);
        }
    }
}
