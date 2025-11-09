# Online Survey Application

A full-stack web application built with Spring Boot and Thymeleaf that enables businesses to collect structured customer feedback efficiently. This project demonstrates end-to-end development of a practical tool that delivers measurable business value through data-driven customer insights.

---

## 🎯 Business Purpose

Modern businesses rely on customer feedback to make informed decisions about service improvements. This application streamlines the feedback collection process by providing:

- **Simple, user-friendly forms** that encourage higher survey completion rates
- **Structured data collection** for easy analysis and actionable insights
- **Persistent storage** ensuring no customer feedback is lost
- **Scalable architecture** ready for integration with analytics platforms

The application can be deployed across multiple business touchpoints—websites, kiosks, or mobile platforms—making it a versatile solution for enterprises looking to understand customer satisfaction and identify improvement opportunities.

---

## 🛠️ Tech Stack

| Layer | Technologies |
|-------|---|
| **Backend Framework** | Spring Boot 3.x with Spring MVC |
| **Template Engine** | Thymeleaf (Server-side rendering) |
| **Database** | H2 Database (Development); easily scalable to MySQL/PostgreSQL |
| **ORM** | JPA/Hibernate |
| **Frontend Styling** | Bootstrap 5.3.2 |
| **Build Tool** | Maven |
| **Language** | Java |

---

## ✨ Key Features

✅ **Intuitive Form Design** – Clean, responsive interface built with Bootstrap 5  
✅ **Structured Data Collection** – Multi-field survey capturing name, email, and two-tier rating systems  
✅ **Input Validation** – Client-side and server-side validation for data integrity  
✅ **Persistent Storage** – All survey responses automatically saved to the database  
✅ **User Feedback Loop** – Thank you page confirms successful submission  
✅ **Scalable Architecture** – MVC pattern enables easy addition of features (analytics, reporting, exports)

---

## 🏗️ Project Architecture

```
Online Survey Application
├── Model Layer (Survey Entity)
│   └── Manages data structure and persistence
├── Repository Layer (SurveyRepository)
│   └── Handles database operations
├── Service Layer (SurveyService/SurveyServiceImpl)
│   └── Business logic and transaction management
├── Controller Layer (SurveyController)
│   └── Request routing and view management
└── View Layer (Thymeleaf Templates)
    └── form.html, thankYou.html
```

This clean separation of concerns ensures maintainability, testability, and readiness for feature expansion.

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+

### Installation & Running

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd online-survey
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
    - Survey Form: `http://localhost:8080/form`
    - H2 Console (optional): `http://localhost:8080/h2-console`
        - Username: `sa`
        - Password: `password`

---

## 📊 How It Works

1. **User navigates to the survey form** – A clean, responsive interface greets the customer
2. **User completes the survey** – Provides name, email, and rates overall service and experience on a 1-5 scale, with optional feedback
3. **Form submission** – Data is validated and sent to the backend
4. **Data persistence** – Spring Boot automatically saves the survey response to the database
5. **User confirmation** – Customer is redirected to a thank you page, confirming successful submission
6. **Data ready for analysis** – Survey responses are now available in the database for analytics and reporting

---

## 💡 Business Value & Growth Potential

This application demonstrates several enterprise-ready capabilities:

- **Data Collection Pipeline** – Foundation for building customer insights dashboards
- **Scalability Ready** – Architecture supports high-volume survey submissions across multiple channels
- **Integration Points** – Can connect to email marketing, CRM systems, or business intelligence tools
- **Compliance Foundation** – Structured data storage enables GDPR/privacy compliance features
- **Analytics Ready** – Stored survey data can feed into reporting, segmentation, and predictive analytics

### Future Enhancement Opportunities:
- Add CSV/Excel export for survey results
- Implement user authentication for survey management
- Create analytics dashboard to visualize feedback trends
- Build notification system to alert teams of low satisfaction scores
- Develop mobile-responsive admin panel for survey campaign management

---

## 🎓 What This Project Demonstrates

**Technical Competencies:**
- Full-stack Spring Boot application development
- MVC architecture and design patterns
- Database design and JPA/Hibernate integration
- RESTful controller design and form handling
- Frontend integration with template engines

**Professional Skills:**
- Problem-solving through practical application development
- Clean code and architectural thinking
- Business problem identification and solution design
- Ability to deliver working solutions that create value

---

## 📝 License

This project is open source and available under the MIT License.

---

**Built with attention to both technical excellence and business value delivery.**