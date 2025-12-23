package club.redux.BooklistSystem.service.Base;

import club.redux.BooklistSystem.dao.Base.RepositoryBaseUser;
import club.redux.BooklistSystem.entity.EntityUser;
import club.redux.BooklistSystem.entity.base.EntityBaseUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * <p>ServiceBaseUser类是一个抽象类，集成了一些关于用户的基本方法</p>
 *
 * @param <T> Entity类型
 * @param <R> Repository类型
 */
public abstract class ServiceBaseUser<T extends EntityBaseUser, R extends JpaRepository<T, Integer> & RepositoryBaseUser<T>> extends ServiceBase<T, R> {

    protected ServiceBaseUser(R repository) {
        super(repository);
    }

    /**
     * <p>根据用户名查找用户</p>
     *
     * @param name 用户名
     * @return 包含用户的Optional对象，如果不存在则为空
     */
    public Optional<T> findByUsername(String name) {
        return repository.findByUsername(name);
    }

    /**
     * <p>根据用户名和密码查找用户</p>
     *
     * @param name     用户名
     * @param password 密码
     * @return 包含用户的Optional对象，如果不存在则为空
     */
    public Optional<T> findByUsernameAndPassword(String name, String password) {
        return repository.findByUsernameAndPassword(name, password);
    }

//    public Optional<EntityUser> findByUsernameAndPassword(String name, String password) {
//        return repository.findByUsernameAndPassword(name, password);
//    }
}
