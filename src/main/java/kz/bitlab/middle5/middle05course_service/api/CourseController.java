package kz.bitlab.middle5.middle05course_service.api;

import kz.bitlab.middle5.middle05course_service.request.CourseRequest;
import kz.bitlab.middle5.middle05course_service.response.CourseResponse;
import kz.bitlab.middle5.middle05course_service.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponse> addCourse(@RequestBody CourseRequest request)
    {
        return new ResponseEntity<>(courseService.createCourse(request), HttpStatus.CREATED);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourseById(@PathVariable(name = "id") Long id) {
        return new ResponseEntity<>(courseService.getCourseById(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {
        return new ResponseEntity<>(courseService.getCourses(), HttpStatus.OK);
    }
}
