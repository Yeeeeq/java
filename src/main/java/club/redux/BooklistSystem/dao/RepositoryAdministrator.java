package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.dao.Base.RepositoryBaseUser;
import club.redux.BooklistSystem.entity.EntityAdministrator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RepositoryAdministrator extends RepositoryBaseUser<EntityAdministrator>, JpaRepository<EntityAdministrator, Integer> {
}
