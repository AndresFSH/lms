package edu.unimag.lms.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "instructors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Instructor {

    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;

    @OneToOne(mappedBy = "instructor", fetch = FetchType.EAGER) private InstructorProfile instructorProfile;

    @Column(name = "email", nullable = false, unique = true) private String email;
    @Column(name = "full_name", nullable = false) private String fullName;
    @Column(name = "created_at", nullable = false) private Instant createdAt;
    @Column(name = "updated_at") private Instant updatedAt;

    @OneToMany(mappedBy = "instructor", fetch = FetchType.LAZY) private List<Course> courses;

}
