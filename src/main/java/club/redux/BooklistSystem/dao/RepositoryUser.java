package club.redux.BooklistSystem.dao;

import club.redux.BooklistSystem.dao.Base.RepositoryBaseUser;
import club.redux.BooklistSystem.entity.EntityUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryUser extends RepositoryBaseUser<EntityUser>, JpaRepository<EntityUser, Integer> {

}
