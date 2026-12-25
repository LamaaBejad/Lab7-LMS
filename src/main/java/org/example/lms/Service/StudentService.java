package org.example.lms.Service;

import lombok.RequiredArgsConstructor;
import org.example.lms.Model.Bootcamp;
import org.example.lms.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final BootcampService bootcampService;

    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public boolean updateStudent(String id, Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }


    public int enrollStudent(String studentId, String bootcampId) {
        Student student = getStudentById(studentId);
        if (student == null) {
            return 0;
        }
        Bootcamp bootcamp = bootcampService.getBootcampById(bootcampId);
        if (bootcamp == null) {
            return 1;
        }
        if (student.getBootcampId() != null) {
            return 2;
        }
        if (bootcamp.getEnrolledCount() >= bootcamp.getCapacity()) {
            return 3;
        }
        student.setBootcampId(bootcampId);
        bootcamp.setEnrolledCount(bootcamp.getEnrolledCount() + 1);
        return 4;
    }


    public ArrayList<Student> getHonourStudents() {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getGpa() >= 4.5) {
                result.add(s);
            }
        }
        return result;
    }


    public ArrayList<Student> getStudentsByBootcamp(String bootcampId) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (bootcampId.equals(s.getBootcampId())) {
                result.add(s);
            }
        }
        return result;
    }


    public int completeStudent(String id) {
        Student student = getStudentById(id);
        if (student == null) {
            return 0;
        }
        if (student.getBootcampId() == null) {
            return 1;
        }
        if (student.getCompleted()) {
            return 2;
        }
        student.setCompleted(true);
        return 3;
    }
}
