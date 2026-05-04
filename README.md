# Student Mark Analyzer

> A console-based Java applicaton designed to manage exam, student and their performance analysis.

---

## Overview

**Student Mark Analyzer** is a Java console application.
It allows user to create exams, mangae student records, and generate insightful result such as pass/fail status and distinction analysis.
---

## Features

* Create and manage multiple exams
* Add students and assign subject marks
* Automatic pass/fail evaluation
* Distinction detection by subject criteria
* Calculate highest and lowest total marks

---

## Architecture & Design

This project follows a **Layered Archiecture** to separate concerns:

```
Presentation (UI)
	↓
Controller (Flow Control)
	↓
Service(Logic)
	↓
Domain(Exam, Student, Subject)
	↓
Data (ExamRepository)
```

### Key Design Principles
* Separation of Concerns
* Encapsulation read-only collections
* Immutable read-only collections
* On-demand computation (no unnecessary state storage)

---

##Tech Stack
* Java
* Java Collections Framework

---

## How to Run

```bash
# Clone repository
git clone https://github.com/aungmyo-learner/Student-Marks-Analyzer.git

# Open in IDE (Eclipse / IntelliJ)

# Run main class
StudentMarksAnalyzer.java
```

---

## Example Output

```
Enter Exam's name.
october
Your Exam isn't exist.
1. Do you list your exam?  0.Cancel
1
1.Add Student 0.Exit
1
Enter Your Name for october Exam
Jones
Choice:
1.Myanmar
2.English
3.Mathematics
4.Chemistry
5.Physics
6.Biology
7.Ecology
1
Enter mark.
80
1.Continue 0.Stop
1
Enter Exam's name.
october
1.Add Student 0.Exit
1
Enter Your Name for october Exam
james
Choice:
1.Myanmar
2.English
3.Mathematics
4.Chemistry
5.Physics
6.Biology
7.Ecology
1
Enter mark.
39
1.Continue 0.Stop
0
Enter you want to know exam.
october
Answer Student: 2
Passed and  Distinction Student's List.
jones 	Myanmar 
___________________________________________
Highest Mark: 80
Lowest Mark: 39
___________________________________________
Failed Student's List.
james

```

---

## Core Logic Highlights

* Pass Criteria All subject >= 40
* Distinction:

  * Myanmar / English ≥ 75
  * Other subjects ≥ 80

---

## Future Improvements

* File/database persistence
* GUI version (JavaFX / Swing)
* REST API version (Spring Boot)
* Advanced analytics (average, ranking)
* Export results (CSV / PDF)

---

## Screenshots (Optional)

*Add screenshots here if available*

---

Author
**Aung Myo**

---

## What I Learned

* Designing layered architecture
* Writing clean and maintainable Java code
* Managing state vs computing on demand
* Structuring real-world console applications

---
