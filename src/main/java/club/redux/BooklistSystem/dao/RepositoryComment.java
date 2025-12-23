package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.entity.EntityComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepositoryComment extends JpaRepository<EntityComment, Integer> {

    List<EntityComment> findAllByBookId(int id);

    List<EntityComment> findAllByBooklistId(int id);

    void deleteByBooklistId(int booklistId);

    void deleteByBookId(int bookId);

}
