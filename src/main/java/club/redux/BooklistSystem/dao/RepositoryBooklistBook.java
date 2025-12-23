package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.entity.EntityBooklistBook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RepositoryBooklistBook extends JpaRepository<EntityBooklistBook, Integer> {
    Page<EntityBooklistBook> findAllPageByBooklistId(int booklistId, Pageable pageable);

    List<EntityBooklistBook> findAllByBooklistId(int booklistId);

    Optional<EntityBooklistBook> findByBooklistIdAndBookId(int booklistId, int bookId);

    void deleteByBooklistId(int booklistId);

    void deleteByBookId(int bookId);
}
