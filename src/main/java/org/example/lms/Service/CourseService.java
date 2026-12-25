package org.example.lms.Service;

import org.example.lms.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public boolean updateCourse(String id, Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    // Logic 1: all courses that belong to one bootcamp
    public ArrayList<Course> getCoursesByBootcamp(String bootcampId) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getBootcampId().equals(bootcampId)) {
                result.add(c);
            }
        }
        return result;
    }

    // Logic 2: courses with one level
    public ArrayList<Course> getCoursesByLevel(String level) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getLevel().equals(level)) {
                result.add(c);
            }
        }
        return result;
    }

    // Logic 3: courses with hours X or above
    public ArrayList<Course> getCoursesByMinHours(Integer hours) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getHours() >= hours) {
                result.add(c);
            }
        }
        return result;
    }

    // Logic 4: total hours of all courses in one bootcamp
    public int getTotalHours(String bootcampId) {
        int total = 0;
        for (Course c : courses) {
            if (c.getBootcampId().equals(bootcampId)) {
                total = total + c.getHours();
            }
        }
        return total;
    }
}
