package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.entity.EntityLiked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RepositoryLiked extends JpaRepository<EntityLiked, Integer> {
    Optional<EntityLiked> findByBooklistIdAndUserId(int booklistId, int userId);

    List<EntityLiked> findAllByBooklistId(int booklistId);

    void deleteByBooklistId(int booklistId);
}
