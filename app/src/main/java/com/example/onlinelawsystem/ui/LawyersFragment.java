package com.example.onlinelawsystem.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.onlinelawsystem.adapter.LawyerAdapter;
import com.example.onlinelawsystem.databinding.FragmentLawyersBinding;
import com.example.onlinelawsystem.model.Lawyer;
import com.example.onlinelawsystem.repository.LawSystemRepository;

import java.util.List;

public class LawyersFragment extends Fragment {

    private FragmentLawyersBinding binding;
    private LawyerAdapter adapter;
    private String selectedCategory = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLawyersBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null && getArguments().containsKey("category")) {
            selectedCategory = getArguments().getString("category", "All");
        }

        LawSystemRepository repo = LawSystemRepository.getInstance();
        List<Lawyer> lawyers = repo.searchLawyers("", selectedCategory);

        adapter = new LawyerAdapter(lawyers, this::showConsultDialog);
        binding.rvAllLawyers.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvAllLawyers.setAdapter(adapter);

        binding.etSearchLawyers.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                List<Lawyer> filtered = repo.searchLawyers(s.toString(), selectedCategory);
                adapter.updateList(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void showConsultDialog(Lawyer lawyer) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Book Consultation")
                .setMessage("Request consultation with " + lawyer.getName() + " (" + lawyer.getSpecialization() + ")?\n\nConsultation Fee: ₹" + (int) lawyer.getConsultationFee() + "\nContact: " + lawyer.getPhone())
                .setPositiveButton("Confirm Booking", (dialog, which) -> {
                    Toast.makeText(requireContext(), "Consultation request sent to " + lawyer.getName(), Toast.LENGTH_LONG).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
