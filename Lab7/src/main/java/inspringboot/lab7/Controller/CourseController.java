package inspringboot.lab7.Controller;

import inspringboot.lab7.ApiResponse.ApiResponse;
import inspringboot.lab7.Model.Course;
import inspringboot.lab7.Servise.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {


    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<ArrayList<Course>> getAll() {
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(201).body(new ApiResponse("course added"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> update(@PathVariable int index,
                                    @RequestBody @Valid Course course,
                                    Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean updated = courseService.updateCourse(index, course);
        if (!updated) {
            return ResponseEntity.status(404).body(new ApiResponse("index not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("course updated"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> delete(@PathVariable int index) {
        boolean deleted = courseService.deleteCourse(index);
        if (!deleted) {
            return ResponseEntity.status(404).body(new ApiResponse("index not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("course deleted"));
    }

    @GetMapping("/by-teacher/{name}")
    public ResponseEntity<ArrayList<Course>> getByTeacher(@PathVariable String name) {
        return ResponseEntity.status(200).body(courseService.getCoursesByTeacher(name));
    }

    @GetMapping("/started/{started}")
    public ResponseEntity<ArrayList<Course>> getByStarted(@PathVariable boolean started) {
        return ResponseEntity.status(200).body(courseService.getCoursesByStarted(started));
    }

    @PutMapping("/start/{index}")
    public ResponseEntity<?> startCourse(@PathVariable int index) {
        boolean started = courseService.startCourse(index);
        if (!started) {
            return ResponseEntity.status(400).body(new ApiResponse("cannot start course"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("course started"));
    }

    @GetMapping("/remaining-seats/{index}/{currentStudents}")
    public ResponseEntity<?> getRemainingSeats(@PathVariable int index,
                                               @PathVariable int currentStudents) {
        int remaining = courseService.getRemainingSeats(index, currentStudents);
        if (remaining == 0) {
            return ResponseEntity.status(404).body(new ApiResponse("index not found"));
        }
        return ResponseEntity.status(200).body(remaining);
    }
}