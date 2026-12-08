CREATE DATABASE IF NOT EXISTS cliniccare_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE cliniccare_db;

CREATE TABLE users (
                       user_id INT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password_hash VARCHAR(100) NOT NULL,
                       full_name VARCHAR(100) NOT NULL,
                       role ENUM('ADMIN', 'RECEPTIONIST', 'DOCTOR') NOT NULL,
                       is_active BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE specialties (
                             specialty_id INT AUTO_INCREMENT PRIMARY KEY,
                             name VARCHAR(60) NOT NULL UNIQUE,
                             description VARCHAR(255)
);

CREATE TABLE doctors (
                         doctor_id INT AUTO_INCREMENT PRIMARY KEY,
                         user_id INT NULL UNIQUE,
                         full_name VARCHAR(100) NOT NULL,
                         specialty_id INT NOT NULL,
                         phone VARCHAR(20),
                         consultation_fee DECIMAL(10,2) NOT NULL,
                         work_start TIME NOT NULL,
                         work_end TIME NOT NULL,
                         is_available BOOLEAN NOT NULL DEFAULT TRUE,
                         created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         CONSTRAINT fk_doctors_user FOREIGN KEY (user_id) REFERENCES users(user_id),
                         CONSTRAINT fk_doctors_specialty FOREIGN KEY (specialty_id) REFERENCES specialties(specialty_id)
);

CREATE TABLE patients (
                          patient_id INT AUTO_INCREMENT PRIMARY KEY,
                          full_name VARCHAR(100) NOT NULL,
                          gender ENUM('M', 'F') NOT NULL,
                          date_of_birth DATE,
                          phone VARCHAR(20) NOT NULL,
                          email VARCHAR(100),
                          address VARCHAR(255),
                          blood_type VARCHAR(5),
                          is_active BOOLEAN NOT NULL DEFAULT TRUE,
                          created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE appointments (
                              appointment_id INT AUTO_INCREMENT PRIMARY KEY,
                              patient_id INT NOT NULL,
                              doctor_id INT NOT NULL,
                              appointment_date DATETIME NOT NULL,
                              duration_min INT NOT NULL,
                              status ENUM('SCHEDULED', 'COMPLETED', 'CANCELLED', 'NO_SHOW') NOT NULL DEFAULT 'SCHEDULED',
                              reason VARCHAR(255),
                              created_by INT NOT NULL,
                              created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT fk_appointments_patient FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
                              CONSTRAINT fk_appointments_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
                              CONSTRAINT fk_appointments_user FOREIGN KEY (created_by) REFERENCES users(user_id)
);

CREATE TABLE visits (
                        visit_id INT AUTO_INCREMENT PRIMARY KEY,
                        appointment_id INT NOT NULL UNIQUE,
                        visit_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        complaint TEXT,
                        diagnosis TEXT,
                        notes TEXT,
                        follow_up_date DATE,
                        total_fee DECIMAL(10,2) NOT NULL,
                        discount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
                        CONSTRAINT fk_visits_appointment FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id)
);

CREATE TABLE prescriptions (
                               prescription_id INT AUTO_INCREMENT PRIMARY KEY,
                               visit_id INT NOT NULL,
                               medicine_name VARCHAR(100) NOT NULL,
                               dosage VARCHAR(50) NOT NULL,
                               frequency VARCHAR(50) NOT NULL,
                               duration_days INT NOT NULL,
                               instructions VARCHAR(255),
                               CONSTRAINT fk_prescriptions_visit FOREIGN KEY (visit_id) REFERENCES visits(visit_id)
);

CREATE TABLE payments (
                          payment_id INT AUTO_INCREMENT PRIMARY KEY,
                          visit_id INT NOT NULL,
                          amount_paid DECIMAL(10,2) NOT NULL,
                          method ENUM('CASH', 'CARD', 'OTHER') NOT NULL,
                          paid_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          received_by INT NOT NULL,
                          note VARCHAR(255),
                          CONSTRAINT fk_payments_visit FOREIGN KEY (visit_id) REFERENCES visits(visit_id),
                          CONSTRAINT fk_payments_user FOREIGN KEY (received_by) REFERENCES users(user_id)
);

CREATE TABLE audit_logs (
                            log_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            user_id INT NOT NULL,
                            action VARCHAR(50) NOT NULL,
                            entity VARCHAR(50) NOT NULL,
                            entity_id INT,
                            details VARCHAR(500),
                            created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_audit_logs_user FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE INDEX idx_appointments_date ON appointments(appointment_date);
CREATE INDEX idx_appointments_doctor_date ON appointments(doctor_id, appointment_date);
CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_prescriptions_visit ON prescriptions(visit_id);
CREATE INDEX idx_payments_visit ON payments(visit_id);
CREATE INDEX idx_audit_logs_user_date ON audit_logs(user_id, created_at);