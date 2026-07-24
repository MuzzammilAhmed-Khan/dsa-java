package com.muzzammil.dsajava.domain;

import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "progress")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProgressStatus status;

    private int attempts;

    private LocalDateTime solvedAt;

    private boolean revisit;

    @Column(columnDefinition = "TEXT")
    private String personalNotes;

    @PrePersist
    void onCreate() {
        status = ProgressStatus.NOT_STARTED;
        attempts = 0;
    }
}
