package edu.unimag.lms.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lesson {

    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;

    @ManyToOne(optional = false,  fetch = FetchType.EAGER)
    @JoinColumn(name = "course_id", nullable = false) private Course course;

    @Column(name = "title") private String title;
    @Column(name = "order_index") private int orderIndex;

}
