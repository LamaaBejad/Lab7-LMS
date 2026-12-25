package org.example.lms.Service;

import org.example.lms.Model.Bootcamp;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class BootcampService {

    ArrayList<Bootcamp> bootcamps = new ArrayList<>();

    public ArrayList<Bootcamp> getBootcamps() {
        return bootcamps;
    }

    public void addBootcamp(Bootcamp bootcamp) {
        bootcamps.add(bootcamp);
    }

    public boolean updateBootcamp(String id, Bootcamp bootcamp) {
        for (int i = 0; i < bootcamps.size(); i++) {
            if (bootcamps.get(i).getId().equals(id)) {
                bootcamps.set(i, bootcamp);
                return true;
            }
        }
        return false;
    }

    public boolean deleteBootcamp(String id) {
        for (int i = 0; i < bootcamps.size(); i++) {
            if (bootcamps.get(i).getId().equals(id)) {
                bootcamps.remove(i);
                return true;
            }
        }
        return false;
    }

    public Bootcamp getBootcampById(String id) {
        for (Bootcamp b : bootcamps) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    // Logic 1: bootcamps that still have free seats
    public ArrayList<Bootcamp> getAvailableBootcamps() {
        ArrayList<Bootcamp> result = new ArrayList<>();
        for (Bootcamp b : bootcamps) {
            if (b.getEnrolledCount() < b.getCapacity()) {
                result.add(b);
            }
        }
        return result;
    }

    // Logic 2: bootcamps that start after today
    public ArrayList<Bootcamp> getUpcomingBootcamps() {
        ArrayList<Bootcamp> result = new ArrayList<>();
        for (Bootcamp b : bootcamps) {
            if (b.getStartDate().isAfter(LocalDate.now())) {
                result.add(b);
            }
        }
        return result;
    }

    // Logic 3: change the capacity of a bootcamp
    // 0 = not found, 1 = new capacity is less than enrolled students, 2 = changed
    public int changeCapacity(String id, Integer capacity) {
        Bootcamp bootcamp = getBootcampById(id);
        if (bootcamp == null) {
            return 0;
        }
        if (capacity < bootcamp.getEnrolledCount()) {
            return 1;
        }
        bootcamp.setCapacity(capacity);
        return 2;
    }
}
