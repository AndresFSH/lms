package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.InstructorProfile;
import edu.unimag.lms.repositories.InstructorProfileRepository;

public class InstructorProfileRepositoryTestFactory {

    public static InstructorProfile save(InstructorProfileRepository ipRepo, Instructor instructor,
                                         String phone, String bio) {
        return ipRepo.save(InstructorProfile.builder().instructor(instructor).phone(phone).bio(bio).build());
    }

    public static InstructorProfile save(InstructorProfileRepository ipRepo, Instructor instructor, String bio) {
        return ipRepo.save(InstructorProfile.builder().instructor(instructor).phone("+01112223").bio(bio).build());
    }

    public static InstructorProfile save(InstructorProfileRepository ipRepo, Instructor instructor) {
        return ipRepo.save(InstructorProfile.builder().instructor(instructor).phone("+01112223").bio("bio").build());
    }

}
