package com.example.onlinelawsystem.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.onlinelawsystem.adapter.LegalArticleAdapter;
import com.example.onlinelawsystem.databinding.FragmentLegalGuideBinding;
import com.example.onlinelawsystem.model.LegalArticle;
import com.example.onlinelawsystem.repository.LawSystemRepository;

public class LegalGuideFragment extends Fragment {

    private FragmentLegalGuideBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLegalGuideBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        LegalArticleAdapter adapter = new LegalArticleAdapter(
                LawSystemRepository.getInstance().getArticles(),
                this::showArticleDialog
        );

        binding.rvGuideArticles.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvGuideArticles.setAdapter(adapter);
    }

    private void showArticleDialog(LegalArticle article) {
        new AlertDialog.Builder(requireContext())
                .setTitle(article.getTitle() + " (" + article.getCategory() + ")")
                .setMessage(article.getContent())
                .setPositiveButton("Close", null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
