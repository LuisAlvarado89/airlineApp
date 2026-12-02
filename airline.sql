CREATE DATABASE aerolinea;
USE aerolinea;

CREATE TABLE airline (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE flight (
    flight_number INT PRIMARY KEY,
    origin VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    gate VARCHAR(20) NOT NULL,
    airline_id INT,
    FOREIGN KEY (airline_id) REFERENCES airline(id)
);

CREATE TABLE passenger (
    nif VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    seat INT NOT NULL,
    flight_number INT,
    FOREIGN KEY (flight_number) REFERENCES flight(flight_number)
);