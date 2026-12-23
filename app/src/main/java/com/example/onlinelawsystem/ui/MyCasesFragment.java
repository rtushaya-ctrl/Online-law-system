package com.example.onlinelawsystem.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.onlinelawsystem.adapter.CaseAdapter;
import com.example.onlinelawsystem.databinding.FragmentMyCasesBinding;
import com.example.onlinelawsystem.repository.LawSystemRepository;

public class MyCasesFragment extends Fragment {

    private FragmentMyCasesBinding binding;
    private CaseAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMyCasesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        refreshCasesList();
    }

    public void refreshCasesList() {
        if (binding != null) {
            adapter = new CaseAdapter(LawSystemRepository.getInstance().getCaseRequests());
            binding.rvMyCases.setLayoutManager(new LinearLayoutManager(requireContext()));
            binding.rvMyCases.setAdapter(adapter);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshCasesList();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
