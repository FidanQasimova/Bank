package org.bank.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 34]

    @Column(nullable = false)
    private String firstName; // [cite: 35]

    @Column(nullable = false)
    private String lastName; // [cite: 35]

    @Column(unique = true, nullable = false)
    private String email; // [cite: 36]

    private String phoneNumber; // [cite: 37]

    private String pin; // [cite: 38]

    @Enumerated(EnumType.STRING)
    private CustomerStatus status; //

    private LocalDateTime createdAt; // [cite: 40]
    private LocalDateTime updatedAt; // [cite: 40]

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = CustomerStatus.ACTIVE;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}