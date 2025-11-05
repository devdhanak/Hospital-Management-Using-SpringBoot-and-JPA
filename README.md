# 🏥 Hospital Management System (Spring Boot + Spring Data JPA)

## 📋 Overview
The **Hospital Management System (HMS)** is a comprehensive backend built using **Spring Boot** and **Spring Data JPA** that simplifies hospital operations and record management.

It allows efficient handling of **patients, doctors, appointments, departments, and medical records**, all while following a modular and maintainable architecture.

This project implements the **Controller–Service–Repository pattern** to ensure clean separation of concerns and scalable development.

---

## 🚀 Features

- ✅ **Doctor Management:** Add, update, delete, and view doctors with their departments and specializations.  
- ✅ **Patient Management:** Register and manage patient records, admissions, and discharges.  
- ✅ **Appointment Scheduling:** Schedule, update, and cancel appointments between doctors and patients.  
- ✅ **Department Management:** Maintain a list of hospital departments like Cardiology, Neurology, etc.  
- ✅ **Entity Relationships:** Proper use of JPA relationships with correct **fetch types** and **cascade operations**.  

---

## 🧩 Tech Stack

| Layer | Technology |
|-------|-------------|
| **Backend Framework** | Spring Boot |
| **Data Access Layer** | Spring Data JPA (Hibernate) |
| **Database** | MySQL / PostgreSQL |
| **Build Tool** | Maven |
| **Programming Language** | Java 17+ |

---

## 🏗️ Architecture

This project follows a **3-Layer Architecture**:

Each module (Doctor, Patient, Department, Appointment, etc.) is structured into dedicated packages.

---

## 🧠 Entity Relationships

- **Doctor ↔ Department** → `ManyToOne`
- **Doctor ↔ Patient** → `ManyToMany`
- **Appointment ↔ Doctor/Patient** → `ManyToOne`
- **Department ↔ Hospital** → `OneToMany`

All relationships are implemented using:
```java
@OneToMany, @ManyToOne, @ManyToMany, @OneToOne


