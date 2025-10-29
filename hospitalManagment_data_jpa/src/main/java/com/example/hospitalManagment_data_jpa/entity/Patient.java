package com.example.hospitalManagment_data_jpa.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(
    name = "patient_tbl",
    uniqueConstraints = {
        @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"} ),
        @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name","birthDate"})
    },
    // It is used to fast the retrieval process
    indexes = {
        @Index(name = "idx_patient_birth_date", columnList = "birthDate")
    }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private LocalDate birthDate;
    private String email;
    private String gender;

    public Patient(String name, LocalDate birthDate, String email, String gender) {
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.gender = gender;
    }
}



