package inspringboot.lab7.Servise;

import inspringboot.lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getAllCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public boolean updateCourse(int index, Course course) {
        if (index < 0 || index >= courses.size()) {
            return false;
        }
        courses.set(index, course);
        return true;
    }

    public boolean deleteCourse(int index) {
        if (index < 0 || index >= courses.size()) {
            return false;
        }
        courses.remove(index);
        return true;
    }

    public ArrayList<Course> getCoursesByTeacher(String teacherName) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTeacherName().equalsIgnoreCase(teacherName)) {
                result.add(c);
            }
        }
        return result;
    }

    public ArrayList<Course> getCoursesByStarted(boolean started) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getStarted() == started) {
                result.add(c);
            }
        }
        return result;
    }

    public boolean startCourse(int index) {
        if (index < 0 || index >= courses.size()) {
            return false;
        }
        Course c = courses.get(index);
        if (c.getStarted()) {
            return false;
        }
        c.setStarted(true);
        return true;
    }

    public int getRemainingSeats(int index, int currentStudents) {
        if (index < 0 || index >= courses.size()) {
            return 0;
        }
        Course c = courses.get(index);
        return c.getCapacity();
    }
}
