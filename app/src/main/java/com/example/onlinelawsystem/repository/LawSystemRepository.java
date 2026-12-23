package com.example.onlinelawsystem.repository;

import com.example.onlinelawsystem.model.CaseRequest;
import com.example.onlinelawsystem.model.Lawyer;
import com.example.onlinelawsystem.model.LegalArticle;

import java.util.ArrayList;
import java.util.List;

public class LawSystemRepository {
    private static LawSystemRepository instance;
    private final List<Lawyer> lawyers = new ArrayList<>();
    private final List<CaseRequest> caseRequests = new ArrayList<>();
    private final List<LegalArticle> articles = new ArrayList<>();

    private LawSystemRepository() {
        seedMockData();
    }

    public static synchronized LawSystemRepository getInstance() {
        if (instance == null) {
            instance = new LawSystemRepository();
        }
        return instance;
    }

    private void seedMockData() {
        // Lawyers
        lawyers.add(new Lawyer("L1", "Adv. Rajesh Sharma", "Criminal & Civil Law", 15, 4.9, 2500, "Mumbai / Pune",
                "Senior Advocate practicing at Bombay High Court specializing in Criminal Defense and Property Litigation.",
                "+91 98765 43210", "rajesh.sharma@law.com", true));
        lawyers.add(new Lawyer("L2", "Adv. Ananya Deshmukh", "Corporate & Tax Law", 10, 4.8, 3000, "Pune / Tech Park",
                "Corporate consultant specializing in IP registration, Startup contracts, Tax compliance, and M&A.",
                "+91 98220 11223", "ananya.d@corplaw.in", true));
        lawyers.add(new Lawyer("L3", "Adv. Suresh Patil", "Family & Marriage Law", 12, 4.7, 1800, "Pune Court",
                "Compassionate family advocate with expertise in Divorce, Custody, Alimony, and Domestic Relations.",
                "+91 94230 55667", "suresh.patil@familycourt.org", true));
        lawyers.add(new Lawyer("L4", "Adv. Meera Kulkarni", "Property & Real Estate Law", 8, 4.9, 2200, "Pimpri-Chinchwad",
                "Specialist in land title verification, builder disputes, RERA complaints, and property registration.",
                "+91 97654 88990", "meera.k@realestatelaw.in", true));
        lawyers.add(new Lawyer("L5", "Adv. Vikram Seth", "Cyber & Privacy Law", 9, 4.6, 2800, "Pune IT Hub",
                "Cybersecurity attorney handling data privacy, online fraud recovery, IT Act compliance, and defamation.",
                "+91 91234 56789", "vikram.seth@cyberlaw.org", false));

        // Sample Cases
        caseRequests.add(new CaseRequest("C101", "Property Title Dispute - Kothrud", "Property Law",
                "Neighbor encroaching on ancestral residential plot boundary. Need legal notice issued.",
                "Tushaya Roy", "+91 98765 00000", "In Review", "24 May 2024", "Adv. Meera Kulkarni"));
        caseRequests.add(new CaseRequest("C102", "Startup Founders Agreement & IP", "Corporate Law",
                "Drafting shareholder agreements and trademark filing for new SaaS venture in Pune.",
                "Siddharth Verma", "+91 99887 76655", "Scheduled", "28 May 2024", "Adv. Ananya Deshmukh"));
        caseRequests.add(new CaseRequest("C103", "Online Banking Fraud Complaint", "Cyber Law",
                "Unauthorized UPI transaction of Rs. 45,000. Seeking cyber cell escalation and legal notice to bank.",
                "Priya Kulkarni", "+91 97654 32109", "Pending", "01 Jun 2024", "Unassigned"));

        // Legal Articles
        articles.add(new LegalArticle("A1", "Know Your Consumer Rights in India", "Consumer Law",
                "Essential rights under Consumer Protection Act 2019 regarding defective goods and misleading ads.",
                "Consumers have the right to safety, information, choice, and redressal. Complaints can be filed online via NCH portal for claims up to 50 Lakhs at District Commissions.",
                "4 min read"));
        articles.add(new LegalArticle("A2", "Property Inheritance & Will Basics", "Property Law",
                "Guide to drafting a valid Will, probate process, and intestate succession laws for ancestral property.",
                "A Will requires two attesting witnesses. Ancestral property partition rights apply equally to sons and daughters under amended Hindu Succession Act 2005.",
                "6 min read"));
        articles.add(new LegalArticle("A3", "What To Do In Case of Online Financial Fraud", "Cyber Law",
                "Step-by-step procedure to report cybercrime within the golden hour to freeze stolen funds.",
                "Call 1930 Cyber Fraud Helpline within 2 hours. File a complaint at cybercrime.gov.in and submit transaction hash to your bank branch.",
                "5 min read"));
        articles.add(new LegalArticle("A4", "Guide to RERA Complaints for Homebuyers", "Real Estate Law",
                "How to file complaints against builders for delayed possession or structural defects.",
                "Under RERA Section 31, buyers can claim 100% refund with interest or monthly delay compensation through state RERA authority portal.",
                "7 min read"));
    }

    public List<Lawyer> getLawyers() { return lawyers; }

    public List<Lawyer> searchLawyers(String query, String category) {
        List<Lawyer> filtered = new ArrayList<>();
        for (Lawyer l : lawyers) {
            boolean matchesQuery = query == null || query.trim().isEmpty() ||
                    l.getName().toLowerCase().contains(query.toLowerCase()) ||
                    l.getSpecialization().toLowerCase().contains(query.toLowerCase()) ||
                    l.getLocation().toLowerCase().contains(query.toLowerCase());

            boolean matchesCat = category == null || category.equalsIgnoreCase("All") ||
                    l.getSpecialization().toLowerCase().contains(category.toLowerCase());

            if (matchesQuery && matchesCat) {
                filtered.add(l);
            }
        }
        return filtered;
    }

    public List<CaseRequest> getCaseRequests() { return caseRequests; }

    public void addCaseRequest(CaseRequest caseRequest) {
        caseRequests.add(0, caseRequest);
    }

    public List<LegalArticle> getArticles() { return articles; }
}
