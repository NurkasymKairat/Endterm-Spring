package test.midterm2.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import test.midterm2.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {

}
