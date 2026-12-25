package org.example.lms.Service;

import lombok.RequiredArgsConstructor;
import org.example.lms.Model.Certification;
import org.example.lms.Model.Student;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CertificationService {

    private final StudentService studentService;

    ArrayList<Certification> certifications = new ArrayList<>();

    private int counter = 0;

    public ArrayList<Certification> getCertifications() {
        return certifications;
    }

    public void addCertification(Certification certification) {
        certifications.add(certification);
    }

    public boolean updateCertification(String id, Certification certification) {
        for (int i = 0; i < certifications.size(); i++) {
            if (certifications.get(i).getId().equals(id)) {
                certifications.set(i, certification);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCertification(String id) {
        for (int i = 0; i < certifications.size(); i++) {
            if (certifications.get(i).getId().equals(id)) {
                certifications.remove(i);
                return true;
            }
        }
        return false;
    }

    // Logic 1: issue a certificate to a student
    // 0 = student not found, 1 = not enrolled in a bootcamp, 2 = has not completed, 3 = already certified, 4 = issued
    public int issueCertification(String studentId) {
        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            return 0;
        }
        if (student.getBootcampId() == null) {
            return 1;
        }
        if (!student.getCompleted()) {
            return 2;
        }
        for (Certification c : certifications) {
            if (c.getStudentId().equals(studentId)) {
                return 3;
            }
        }
        counter++;
        String id = "c" + counter;
        certifications.add(new Certification(id, studentId, student.getBootcampId(), LocalDate.now()));
        return 4;
    }

    // Logic 2: the certificate of one student
    public Certification getCertificationByStudent(String studentId) {
        for (Certification c : certifications) {
            if (c.getStudentId().equals(studentId)) {
                return c;
            }
        }
        return null;
    }

    // Logic 3: all certificates of one bootcamp
    public ArrayList<Certification> getCertificationsByBootcamp(String bootcampId) {
        ArrayList<Certification> result = new ArrayList<>();
        for (Certification c : certifications) {
            if (c.getBootcampId().equals(bootcampId)) {
                result.add(c);
            }
        }
        return result;
    }

    // Logic 4: certificates issued on or after a date
    public ArrayList<Certification> getCertificationsAfter(LocalDate date) {
        ArrayList<Certification> result = new ArrayList<>();
        for (Certification c : certifications) {
            if (!c.getIssueDate().isBefore(date)) {
                result.add(c);
            }
        }
        return result;
    }
}
