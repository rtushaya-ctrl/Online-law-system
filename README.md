Online Law System
=================

Online Law System is an Android app for finding lawyers, reading about legal topics and submitting case requests. I built it as my final-year project for B.Sc. IT (2023-24) at ICLES' Motilal Jhunjhunwala College, Vashi. In December 2026 I updated it so it builds and runs on the latest Android Studio.

Features
--------

* Home screen with an overview of legal services
* Practice areas such as Civil, Criminal and Property law
* Lawyers list showing experience, location, rating and consultation fee
* Form to submit a new case request
* My Cases screen to see submitted cases
* Legal Guide with short articles

Screenshots
-----------

| Home | Lawyers | My Cases | Legal Guide |
|------|---------|----------|-------------|
| ![Home](screenshots/home.png) | ![Lawyers](screenshots/lawyers.png) | ![Cases](screenshots/cases.png) | ![Guide](screenshots/guide.png) |

Built With
----------

* Java
* Android Studio
* XML layouts and Material Design
* Fragments with bottom navigation
* RecyclerView adapters

Project Structure
-----------------

* adapter: RecyclerView adapters for cases, lawyers and articles
* model: Lawyer, CaseRequest and LegalArticle classes
* repository: data handling
* ui: fragments and the new case dialog

How to Run
----------

1. Clone this repository.
2. Open it in Android Studio and wait for Gradle to sync.
3. Run it on an emulator or a connected phone.

Author
------

Tushaya Roy
LinkedIn: https://www.linkedin.com/in/tushaya-roy-aaa10a405/
