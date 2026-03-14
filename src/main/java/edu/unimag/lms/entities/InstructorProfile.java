package edu.unimag.lms.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "instructors_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InstructorProfile {
    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;

    @OneToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "instructor_id", nullable = false) private Instructor instructor;

    @Column(name = "phone", nullable = false) private String phone;
    @Column(name = "bio", nullable = false) private String bio;
}
