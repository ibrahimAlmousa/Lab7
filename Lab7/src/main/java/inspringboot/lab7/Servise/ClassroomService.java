package inspringboot.lab7.Servise;

import inspringboot.lab7.Model.Classroom;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ClassroomService {

    private final ArrayList<Classroom> classrooms = new ArrayList<>();

    public ArrayList<Classroom> getAllClassrooms() {
        return classrooms;
    }

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    public boolean updateClassroom(int index, Classroom classroom) {
        if (index < 0 || index >= classrooms.size()) {
            return false;
        }
        classrooms.set(index, classroom);
        return true;
    }

    public boolean deleteClassroom(int index) {
        if (index < 0 || index >= classrooms.size()) {
            return false;
        }
        classrooms.remove(index);
        return true;
    }

    public ArrayList<Classroom> getAvailableClassrooms() {
        ArrayList<Classroom> result = new ArrayList<>();
        for (Classroom c : classrooms) {
            if (!c.getReserved()) {
                result.add(c);
            }
        }
        return result;
    }

    public ArrayList<Classroom> getClassroomsByMinChairs(int min) {
        ArrayList<Classroom> result = new ArrayList<>();
        for (Classroom c : classrooms) {
            if (c.getNumberOfChairs() >= min) {
                result.add(c);
            }
        }
        return result;
    }

    public boolean reserveClassroom(int index) {
        if (index < 0 || index >= classrooms.size()) {
            return false;
        }
        Classroom c = classrooms.get(index);
        if (c.getReserved()) {
            return false;
        }
        c.setReserved(true);
        return true;
    }

    public boolean freeClassroom(int index) {
        if (index < 0 || index >= classrooms.size()) {
            return false;
        }
        Classroom c = classrooms.get(index);
        if (!c.getReserved()) {
            return false;
        }
        c.setReserved(false);
        return true;
    }

    public ArrayList<Classroom> getSmartClassrooms() {
        ArrayList<Classroom> result = new ArrayList<>();
        for (Classroom c : classrooms) {
            if (c.getSmart()) {
                result.add(c);
            }
        }
        return result;
    }
}
