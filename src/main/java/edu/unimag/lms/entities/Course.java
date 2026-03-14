package edu.unimag.lms.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "instructor_id", nullable = false) private Instructor instructor;

    @Column(name = "title", nullable = false) private String title;
    @Column(name = "status", nullable = false) private String status;
    @Column(name = "active", nullable = false) private boolean active;
    @Column(name = "created_at", nullable = false) private Instant createdAt;
    @Column(name = "updated_at") private Instant updatedAt;

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY) private List<Lesson> lessons;

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY) private List<Enrollment> enrollments;

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY) private List<Assessment> assessments;


}
