package kz.bitlab.middle5.middle05course_service.repository;

import kz.bitlab.middle5.middle05course_service.model.CourseModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CourseModel, Long> {

}
