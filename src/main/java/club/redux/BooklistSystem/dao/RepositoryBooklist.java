package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.entity.EntityBooklist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryBooklist extends JpaRepository<EntityBooklist, Integer> {

    Page<EntityBooklist> findAllByUserId(int userId, Pageable pageable);

    Page<EntityBooklist> findAllByNameContainingAndTypeContaining(String name, String type, Pageable pageable);

    @Query(value = "SELECT bl FROM EntityBooklist bl LEFT JOIN bl.likes l GROUP BY bl ORDER BY COUNT(l) DESC")
    Page<EntityBooklist> findAllByLikes(Pageable pageable);
}
