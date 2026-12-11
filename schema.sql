-- ClinicCare Database Schema
-- MySQL 8.0

CREATE DATABASE IF NOT EXISTS cms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE cms;

CREATE TABLE specialties (
    specialty_id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(60) NOT NULL,
    description VARCHAR(255),
    PRIMARY KEY (specialty_id),
    UNIQUE KEY uk_specialty_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE users (
    user_id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('Admin', 'Receptionist', 'Doctor') NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE patients (
    patient_id INT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    gender ENUM('M', 'F') NOT NULL,
    date_of_birth DATE NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    address VARCHAR(255),
    blood_type VARCHAR(5),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (patient_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE doctors (
    doctor_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    specialty_id INT NOT NULL,
    phone VARCHAR(20),
    consultation_fee DECIMAL(10, 2) NOT NULL,
    work_start TIME NOT NULL,
    work_end TIME NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (doctor_id),
    UNIQUE KEY uk_doctor_user (user_id),
    CONSTRAINT fk_doctor_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_doctor_specialty FOREIGN KEY (specialty_id) REFERENCES specialties(specialty_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE appointments (
    appointment_id INT NOT NULL AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATETIME NOT NULL,
    duration_min INT NOT NULL DEFAULT 15,
    status ENUM('Pending', 'Completed', 'Cancelled', 'No-show') NOT NULL DEFAULT 'Pending',
    reason VARCHAR(255),
    created_by INT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (appointment_id),
    CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
    CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE,
    CONSTRAINT fk_appointment_created_by FOREIGN KEY (created_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE visits (
    visit_id INT NOT NULL AUTO_INCREMENT,
    appointment_id INT NOT NULL,
    visit_date DATETIME NOT NULL,
    complaint TEXT NOT NULL,
    diagnosis TEXT NOT NULL,
    notes TEXT,
    follow_up_date DATE,
    total_fee DECIMAL(10, 2),
    discount DECIMAL(10, 2) DEFAULT 0,
    PRIMARY KEY (visit_id),
    CONSTRAINT fk_visit_appointment FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE prescriptions (
    prescription_id INT NOT NULL AUTO_INCREMENT,
    visit_id INT NOT NULL,
    medicine_name VARCHAR(100) NOT NULL,
    dosage VARCHAR(50),
    frequency VARCHAR(50),
    duration_days INT,
    instructions VARCHAR(255),
    PRIMARY KEY (prescription_id),
    CONSTRAINT fk_prescription_visit FOREIGN KEY (visit_id) REFERENCES visits(visit_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE payments (
    payment_id INT NOT NULL AUTO_INCREMENT,
    visit_id INT NOT NULL,
    amount_paid DECIMAL(10, 2) NOT NULL,
    method ENUM('Cash', 'Card', 'Insurance') NOT NULL,
    paid_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    received_by INT NOT NULL,
    note VARCHAR(255),
    PRIMARY KEY (payment_id),
    CONSTRAINT fk_payment_visit FOREIGN KEY (visit_id) REFERENCES visits(visit_id) ON DELETE CASCADE,
    CONSTRAINT fk_payment_received_by FOREIGN KEY (received_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE audit_logs (
    log_id BIGINT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    action VARCHAR(50) NOT NULL,
    entity VARCHAR(50) NOT NULL,
    entity_id INT,
    details VARCHAR(500),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (log_id),
    CONSTRAINT fk_audit_user FOREIGN KEY (user_id) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_appointments_doctor ON appointments(doctor_id);
CREATE INDEX idx_appointments_date ON appointments(appointment_date);
CREATE INDEX idx_appointments_status ON appointments(status);
CREATE INDEX idx_visits_appointment ON visits(appointment_id);
CREATE INDEX idx_visits_date ON visits(visit_date);
CREATE INDEX idx_payments_visit ON payments(visit_id);
CREATE INDEX idx_payments_paid_at ON payments(paid_at);
CREATE INDEX idx_audit_logs_user ON audit_logs(user_id);
CREATE INDEX idx_audit_logs_created_at ON audit_logs(created_at);
CREATE INDEX idx_patients_name ON patients(full_name);
CREATE INDEX idx_doctors_name ON doctors(full_name);

INSERT INTO specialties (name, description) VALUES
('General Medicine', 'طب عام'),
('Cardiology', 'أمراض القلب'),
('Pediatrics', 'أطفال'),
('Dermatology', 'جلدية'),
('Gynecology', 'نساء وولادة'),
('Orthopedics', 'عظام ومفاصل');

INSERT INTO users (username, password_hash, full_name, role, is_active) VALUES
('admin', '$2a$10$8K1p7Q4wR2tY6uI8oP0lKjHgFvDsAzXcVbNmQwErTyUiOpAsDfGhJkL', 'مدير النظام', 'Admin', TRUE),
('receptionist', '$2a$10$8K1p7Q4wR2tY6uI8oP0lKjHgFvDsAzXcVbNmQwErTyUiOpAsDfGhJkL', 'موظف الاستقبال', 'Receptionist', TRUE),
('doctor', '$2a$10$8K1p7Q4wR2tY6uI8oP0lKjHgFvDsAzXcVbNmQwErTyUiOpAsDfGhJkL', 'د. أحمد محمد', 'Doctor', TRUE);

INSERT INTO doctors (user_id, full_name, specialty_id, phone, consultation_fee, work_start, work_end, is_available) VALUES
(3, 'د. أحمد محمد', 1, '01000000000', 200.00, '09:00:00', '17:00:00', TRUE);

INSERT INTO patients (full_name, gender, date_of_birth, phone, email, address, blood_type, is_active) VALUES
('محمد علي أحمد', 'M', '1985-05-15', '01011111111', 'mohamed@example.com', 'القاهرة، مصر', 'O+', TRUE),
('فاطمة حسن محمود', 'F', '1990-08-20', '01022222222', 'fatima@example.com', 'الإسكندرية، مصر', 'A+', TRUE);
