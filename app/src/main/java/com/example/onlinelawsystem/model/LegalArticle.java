package com.example.onlinelawsystem.model;

public class LegalArticle {
    private final String id;
    private final String title;
    private final String category;
    private final String summary;
    private final String content;
    private final String readTime;

    public LegalArticle(String id, String title, String category, String summary, String content, String readTime) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.summary = summary;
        this.content = content;
        this.readTime = readTime;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getSummary() { return summary; }
    public String getContent() { return content; }
    public String getReadTime() { return readTime; }
}
