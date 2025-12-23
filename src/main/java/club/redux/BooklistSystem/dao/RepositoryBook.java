package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.entity.EntityBook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RepositoryBook extends JpaRepository<EntityBook, Integer> {
    Optional<EntityBook> findByIsbn(String isbn);

    Page<EntityBook> findAllByNameContaining(String name, Pageable pageable);

}

