# 🚗 CarTracker

A desktop application built with Java + JavaFX to help you track your car's mileage and maintenance.

## 📸 Features

- ✅ Register your car (model, year, initial mileage)
- ✅ Log trips and track total mileage
- ✅ Schedule maintenance services
- ✅ Automatic oil change alert after 10,000 km
- ✅ Data persistence with MySQL database

## 🛠 Tech Stack

- Java 26
- JavaFX 26
- MySQL
- JDBC (MySQL Connector)

## 🚀 How to Run

1. Clone the repository
2. Set up a MySQL database named `cartracker`
3. Add your credentials in `Database.java`
4. Add the MySQL JDBC driver to your project
5. Run `Telamain.java`

## 📌 Database Setup

```sql
CREATE DATABASE cartracker;
USE cartracker;

CREATE TABLE carros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(100) NOT NULL,
    ano INT NOT NULL,
    km_atual DOUBLE NOT NULL,
    situacao VARCHAR(50) DEFAULT 'Regular',
    servicos_agendados TEXT
);

Directed by Angelo