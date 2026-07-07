package com.employee.system.controller;

import com.employee.system.dto.SelfAssessmentDTO;
import com.employee.system.service.SelfAssessmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SelfAssessmentControllerTest {

    @Mock
    private SelfAssessmentService assessmentService;

    @InjectMocks
    private SelfAssessmentController selfAssessmentController;

    @BeforeEach
    void setup() {
        selfAssessmentController = new SelfAssessmentController(assessmentService);
    }

    @Test
    void createAssessment_ReturnsCreatedAssessment() {
        // Arrange
        SelfAssessmentDTO assessmentDTO = new SelfAssessmentDTO();
        when(assessmentService.createAssessment(any(SelfAssessmentDTO.class))).thenReturn(assessmentDTO);

        // Act
        ResponseEntity<SelfAssessmentDTO> response = selfAssessmentController.createAssessment(assessmentDTO);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(assessmentDTO);
    }

    @Test
    void createAssessment_NullAssessmentDTO_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.createAssessment(null));
    }

    @Test
    void getAssessmentById_ReturnsAssessment() {
        // Arrange
        Long id = 1L;
        SelfAssessmentDTO assessment = new SelfAssessmentDTO();
        when(assessmentService.getAssessmentById(id)).thenReturn(assessment);

        // Act
        ResponseEntity<SelfAssessmentDTO> response = selfAssessmentController.getAssessmentById(id);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(assessment);
    }

    @Test
    void getAssessmentById_NullId_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.getAssessmentById(null));
    }

    @Test
    void getAssessmentsByEmployee_ReturnsAssessments() {
        // Arrange
        Long employeeId = 1L;
        List<SelfAssessmentDTO> assessments = List.of(new SelfAssessmentDTO());
        when(assessmentService.getAssessmentsByEmployee(employeeId)).thenReturn(assessments);

        // Act
        ResponseEntity<List<SelfAssessmentDTO>> response = selfAssessmentController.getAssessmentsByEmployee(employeeId);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(assessments);
    }

    @Test
    void getAssessmentsByEmployee_NullEmployeeId_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.getAssessmentsByEmployee(null));
    }

    @Test
    void getAssessmentsByPeriod_ReturnsAssessments() {
        // Arrange
        String period = "2022-01-01";
        List<SelfAssessmentDTO> assessments = List.of(new SelfAssessmentDTO());
        when(assessmentService.getAssessmentsByPeriod(period)).thenReturn(assessments);

        // Act
        ResponseEntity<List<SelfAssessmentDTO>> response = selfAssessmentController.getAssessmentsByPeriod(period);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(assessments);
    }

    @Test
    void getAssessmentsByPeriod_NullPeriod_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.getAssessmentsByPeriod(null));
    }

    @Test
    void getAssessmentsByStatus_ReturnsAssessments() {
        // Arrange
        String status = "active";
        List<SelfAssessmentDTO> assessments = List.of(new SelfAssessmentDTO());
        when(assessmentService.getAssessmentsByStatus(status)).thenReturn(assessments);

        // Act
        ResponseEntity<List<SelfAssessmentDTO>> response = selfAssessmentController.getAssessmentsByStatus(status);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(assessments);
    }

    @Test
    void getAssessmentsByStatus_NullStatus_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.getAssessmentsByStatus(null));
    }

    @Test
    void updateAssessment_ReturnsUpdatedAssessment() {
        // Arrange
        Long id = 1L;
        SelfAssessmentDTO assessmentDTO = new SelfAssessmentDTO();
        when(assessmentService.updateAssessment(id, assessmentDTO)).thenReturn(assessmentDTO);

        // Act
        ResponseEntity<SelfAssessmentDTO> response = selfAssessmentController.updateAssessment(id, assessmentDTO);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(assessmentDTO);
    }

    @Test
    void updateAssessment_NullAssessmentDTO_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.updateAssessment(1L, null));
    }

    @Test
    void deleteAssessment_DeletesAssessment() {
        // Arrange
        Long id = 1L;
        when(assessmentService.deleteAssessment(id)).thenReturn(true);

        // Act
        ResponseEntity<Void> response = selfAssessmentController.deleteAssessment(id);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }

    @Test
    void deleteAssessment_NullId_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> selfAssessmentController.deleteAssessment(null));
    }
}