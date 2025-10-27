import com.example.oa.models.LeaveApplication;
import com.example.oa.services.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {

    private final LeaveService leaveService;

    @Autowired
    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    /**
     * Apply for a leave.
     * @param leaveApplication Details of the leave application.
     * @return A response entity with the status of the operation.
     */
    @PostMapping("/apply")
    public ResponseEntity<?> applyForLeave(@Valid @RequestBody LeaveApplication leaveApplication) {
        leaveService.applyForLeave(leaveApplication);
        return ResponseEntity.ok("Leave application submitted successfully.");
    }

    /**
     * Approve a leave application.
     * @param leaveApplicationId The ID of the leave application to be approved.
     * @return A response entity with the status of the operation.
     */
    @PutMapping("/approve/{id}")
    public ResponseEntity<?> approveLeave(@PathVariable Long leaveApplicationId) {
        leaveService.approveLeave(leaveApplicationId);
        return ResponseEntity.ok("Leave application approved successfully.");
    }

    /**
     * Reject a leave application.
     * @param leaveApplicationId The ID of the leave application to be rejected.
     * @return A response entity with the status of the operation.
     */
    @PutMapping("/reject/{id}")
    public ResponseEntity<?> rejectLeave(@PathVariable Long leaveApplicationId) {
        leaveService.rejectLeave(leaveApplicationId);
        return ResponseEntity.ok("Leave application rejected successfully.");
    }
}

package com.example.oa.models;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class LeaveApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String employeeName;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private String reason;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;

    // Getters and setters omitted for brevity
}

public enum LeaveStatus {
    PENDING, APPROVED, REJECTED
}

package com.example.oa.services;

import com.example.oa.models.LeaveApplication;

public interface LeaveService {
    void applyForLeave(LeaveApplication leaveApplication);
    void approveLeave(Long leaveApplicationId);
    void rejectLeave(Long leaveApplicationId);
}

package com.example.oa.services.impl;

import com.example.oa.models.LeaveApplication;
import com.example.oa.repositories.LeaveApplicationRepository;
import com.example.oa.services.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveApplicationRepository leaveApplicationRepository;

    @Autowired
    public LeaveServiceImpl(LeaveApplicationRepository leaveApplicationRepository) {
        this.leaveApplicationRepository = leaveApplicationRepository;
    }

    @Override
    public void applyForLeave(LeaveApplication leaveApplication) {
        leaveApplication.setStatus(LeaveStatus.PENDING);
        leaveApplicationRepository.save(leaveApplication);
    }

    @Override
    public void approveLeave(Long leaveApplicationId) {
        LeaveApplication leaveApplication = leaveApplicationRepository.findById(leaveApplicationId)
                .orElseThrow(() -> new RuntimeException("Leave application not found"));
        leaveApplication.setStatus(LeaveStatus.APPROVED);
        leaveApplicationRepository.save(leaveApplication);
    }

    @Override
    public void rejectLeave(Long leaveApplicationId) {
        LeaveApplication leaveApplication = leaveApplicationRepository.findById(leaveApplicationId)
                .orElseThrow(() -> new RuntimeException("Leave application not found"));
        leaveApplication.setStatus(LeaveStatus.REJECTED);
        leaveApplicationRepository.save(leaveApplication);
    }
}

package com.example.oa.repositories;

import com.example.oa.models.LeaveApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Long> {
}
```

This code provides a basic structure for a leave management system using Spring Boot. It includes a `LeaveController` to handle HTTP requests, a `LeaveApplication` model to represent leave applications, a `LeaveService` interface to define leave management operations, and a `LeaveServiceImpl` class to implement these operations using a `LeaveApplicationRepository` for data persistence. The code does not include error handling, validation logic, or front-end code, which would be necessary for a complete system.