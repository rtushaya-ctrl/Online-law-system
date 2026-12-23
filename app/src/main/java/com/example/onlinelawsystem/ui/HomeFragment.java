package com.example.onlinelawsystem.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.onlinelawsystem.R;
import com.example.onlinelawsystem.adapter.LawyerAdapter;
import com.example.onlinelawsystem.adapter.LegalArticleAdapter;
import com.example.onlinelawsystem.databinding.FragmentHomeBinding;
import com.example.onlinelawsystem.model.Lawyer;
import com.example.onlinelawsystem.model.LegalArticle;
import com.example.onlinelawsystem.repository.LawSystemRepository;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        LawSystemRepository repo = LawSystemRepository.getInstance();

        // Featured Lawyers Setup
        List<Lawyer> featuredLawyers = repo.getLawyers().subList(0, Math.min(3, repo.getLawyers().size()));
        LawyerAdapter lawyerAdapter = new LawyerAdapter(featuredLawyers, lawyer -> showConsultDialog(lawyer));
        binding.rvFeaturedLawyers.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvFeaturedLawyers.setAdapter(lawyerAdapter);

        // Articles Setup
        List<LegalArticle> homeArticles = repo.getArticles().subList(0, Math.min(2, repo.getArticles().size()));
        LegalArticleAdapter articleAdapter = new LegalArticleAdapter(homeArticles, article -> showArticleDialog(article));
        binding.rvHomeArticles.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvHomeArticles.setAdapter(articleAdapter);

        // Buttons & Chips setup
        binding.btnHomeConsultNow.setOnClickListener(v -> showNewCaseDialog());
        binding.tvViewAllLawyers.setOnClickListener(v -> NavHostFragment.findNavController(this).navigate(R.id.navigation_lawyers));

        binding.chipCivil.setOnClickListener(v -> filterByChip("Civil"));
        binding.chipCriminal.setOnClickListener(v -> filterByChip("Criminal"));
        binding.chipProperty.setOnClickListener(v -> filterByChip("Property"));
        binding.chipCorporate.setOnClickListener(v -> filterByChip("Corporate"));
        binding.chipCyber.setOnClickListener(v -> filterByChip("Cyber"));
    }

    private void filterByChip(String category) {
        Bundle bundle = new Bundle();
        bundle.putString("category", category);
        NavHostFragment.findNavController(this).navigate(R.id.navigation_lawyers, bundle);
    }

    private void showConsultDialog(Lawyer lawyer) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Book Consultation")
                .setMessage("Request consultation with " + lawyer.getName() + " (" + lawyer.getSpecialization() + ")?\n\nConsultation Fee: ₹" + (int) lawyer.getConsultationFee())
                .setPositiveButton("Confirm Booking", (dialog, which) -> {
                    Toast.makeText(requireContext(), "Consultation request sent to " + lawyer.getName(), Toast.LENGTH_LONG).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showArticleDialog(LegalArticle article) {
        new AlertDialog.Builder(requireContext())
                .setTitle(article.getTitle())
                .setMessage(article.getContent())
                .setPositiveButton("Close", null)
                .show();
    }

    private void showNewCaseDialog() {
        NewCaseDialogFragment dialog = new NewCaseDialogFragment();
        dialog.show(getParentFragmentManager(), "NewCaseDialog");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
