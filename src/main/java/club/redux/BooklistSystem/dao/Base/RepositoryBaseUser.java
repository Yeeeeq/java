package club.redux.BooklistSystem.dao.Base;

import club.redux.BooklistSystem.entity.base.EntityBaseUser;

import java.util.Optional;

/**
 * <p>用于提供一些关于用户的基本数据访问服务。</p>
 * <p>不继承JpaRepository，仅作为用户相关的Repository的其中一个基类。</p>
 * <p>例如RepositoryAdministrator就实现了JpaRepository和RepositoryBaseUser两个接口</p>
 *
 * @param <T> Entity类型
 */
public interface RepositoryBaseUser<T extends EntityBaseUser> {
    /**
     * <p>根据用户名查找用户</p>
     */
    public abstract Optional<T> findByUsername(String username);

    /**
     * <p>根据用户名和密码查找用户</p>
     */
    public abstract Optional<T> findByUsernameAndPassword(String username, String password);
}
