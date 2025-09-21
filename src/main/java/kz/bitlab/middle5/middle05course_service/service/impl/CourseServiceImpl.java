package kz.bitlab.middle5.middle05course_service.service.impl;

import kz.bitlab.middle5.middle05course_service.mapper.CourseMapper;
import kz.bitlab.middle5.middle05course_service.repository.CourseRepository;
import kz.bitlab.middle5.middle05course_service.request.CourseRequest;
import kz.bitlab.middle5.middle05course_service.response.CourseResponse;
import kz.bitlab.middle5.middle05course_service.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {


    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseResponse createCourse(final CourseRequest request) {
        var courseModel = courseMapper.toModel(request);
        courseRepository.save(courseModel);

        return courseMapper.toResponse(courseModel);
    }

    @Override
    public List<CourseResponse> getCourses() {
        return courseMapper.toResponseList(courseRepository.findAll());
    }


    @Override
    public CourseResponse getCourseById(final Long id) {
        var courseModel = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        return courseMapper.toResponse(courseModel);
    }
}
