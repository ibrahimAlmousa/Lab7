package inspringboot.lab7.Controller;

import inspringboot.lab7.ApiResponse.ApiResponse;
import inspringboot.lab7.Model.Classroom;
import inspringboot.lab7.Servise.ClassroomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/classroom")
@RequiredArgsConstructor
public class ClassroomController {


    private final ClassroomService classroomService;

    @GetMapping("/get")
    public ResponseEntity<ArrayList<Classroom>> getAll() {
        return ResponseEntity.status(200).body(classroomService.getAllClassrooms());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Classroom classroom, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        classroomService.addClassroom(classroom);
        return ResponseEntity.status(201).body(new ApiResponse("classroom added"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> update(@PathVariable int index,
                                    @RequestBody @Valid Classroom classroom,
                                    Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean updated = classroomService.updateClassroom(index, classroom);
        if (!updated) {
            return ResponseEntity.status(404).body(new ApiResponse("index not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("classroom updated"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> delete(@PathVariable int index) {
        boolean deleted = classroomService.deleteClassroom(index);
        if (!deleted) {
            return ResponseEntity.status(404).body(new ApiResponse("index not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("classroom deleted"));
    }

    @GetMapping("/available")
    public ResponseEntity<ArrayList<Classroom>> getAvailable() {
        return ResponseEntity.status(200).body(classroomService.getAvailableClassrooms());
    }

    @GetMapping("/min-chairs/{min}")
    public ResponseEntity<ArrayList<Classroom>> getByMinChairs(@PathVariable int min) {
        return ResponseEntity.status(200).body(classroomService.getClassroomsByMinChairs(min));
    }

    @PutMapping("/reserve/{index}")
    public ResponseEntity<?> reserve(@PathVariable int index) {
        boolean reserved = classroomService.reserveClassroom(index);
        if (!reserved) {
            return ResponseEntity.status(400).body(new ApiResponse("cannot reserve classroom"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("classroom reserved"));
    }

    @PutMapping("/free/{index}")
    public ResponseEntity<?> free(@PathVariable int index) {
        boolean freed = classroomService.freeClassroom(index);
        if (!freed) {
            return ResponseEntity.status(400).body(new ApiResponse("cannot free classroom"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("classroom freed"));
    }

    @GetMapping("/smart")
    public ResponseEntity<ArrayList<Classroom>> getSmartClassrooms() {
        return ResponseEntity.status(200).body(classroomService.getSmartClassrooms());
    }
}
