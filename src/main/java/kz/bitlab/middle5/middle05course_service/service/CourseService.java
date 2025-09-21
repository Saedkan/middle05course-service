package kz.bitlab.middle5.middle05course_service.service;

import kz.bitlab.middle5.middle05course_service.request.CourseRequest;
import kz.bitlab.middle5.middle05course_service.response.CourseResponse;

import java.util.List;

public interface CourseService {

    CourseResponse createCourse(CourseRequest request);
    List<CourseResponse> getCourses();
    CourseResponse getCourseById(Long id);
}
