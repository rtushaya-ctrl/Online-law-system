package com.example.onlinelawsystem.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinelawsystem.R;
import com.example.onlinelawsystem.model.LegalArticle;

import java.util.List;

public class LegalArticleAdapter extends RecyclerView.Adapter<LegalArticleAdapter.ArticleViewHolder> {

    public interface OnArticleClickListener {
        void onArticleClick(LegalArticle article);
    }

    private final List<LegalArticle> articleList;
    private final OnArticleClickListener listener;

    public LegalArticleAdapter(List<LegalArticle> articleList, OnArticleClickListener listener) {
        this.articleList = articleList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_article_card, parent, false);
        return new ArticleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleViewHolder holder, int position) {
        LegalArticle article = articleList.get(position);
        holder.tvCategory.setText(article.getCategory());
        holder.tvReadTime.setText(article.getReadTime());
        holder.tvTitle.setText(article.getTitle());
        holder.tvSummary.setText(article.getSummary());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onArticleClick(article);
            }
        });
    }

    @Override
    public int getItemCount() {
        return articleList.size();
    }

    static class ArticleViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvReadTime, tvTitle, tvSummary;

        public ArticleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tv_article_category);
            tvReadTime = itemView.findViewById(R.id.tv_article_read_time);
            tvTitle = itemView.findViewById(R.id.tv_article_title);
            tvSummary = itemView.findViewById(R.id.tv_article_summary);
        }
    }
}
