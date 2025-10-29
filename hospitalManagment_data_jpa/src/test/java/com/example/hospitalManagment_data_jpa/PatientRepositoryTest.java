package com.example.hospitalManagment_data_jpa;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.hospitalManagment_data_jpa.entity.Patient;
import com.example.hospitalManagment_data_jpa.repository.PatientRepository;

@DataJpaTest  // ✅ lightweight test for repository layer
public class PatientRepositoryTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    @DisplayName("Test saving and finding a patient by name")
    void testSaveAndFindByName() {
        // Arrange
        Patient patient = new Patient("Mary", LocalDate.of(1995, 6, 10), "mary@gmail.com", "Female");
        patientRepository.save(patient);

        // Act
        Patient foundPatient = patientRepository.findByName("Mary");

        // Assert
        assertThat(foundPatient).isNotNull();
        assertThat(foundPatient.getEmail()).isEqualTo("mary@gmail.com");
        assertThat(foundPatient.getGender()).isEqualTo("Female");
    }

    @Test
    @DisplayName("Test findByName returns null for non-existent patient")
    void testFindByName_NotFound() {
        // Act
        Patient foundPatient = patientRepository.findByName("Mia");

        // Assert
        assertThat(foundPatient).isNull();  // findByName returns null if not found
    }
}
