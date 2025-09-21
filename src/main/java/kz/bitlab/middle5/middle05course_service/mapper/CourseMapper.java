package kz.bitlab.middle5.middle05course_service.mapper;

import kz.bitlab.middle5.middle05course_service.model.CourseModel;
import kz.bitlab.middle5.middle05course_service.request.CourseRequest;
import kz.bitlab.middle5.middle05course_service.response.CourseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    CourseModel toModel(CourseRequest request);
    CourseResponse toResponse(CourseModel model);
    List<CourseResponse> toResponseList(List<CourseModel> models);
}
