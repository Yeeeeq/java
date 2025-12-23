package club.redux.BooklistSystem.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>用户实体基类</p>
 * <p>集成了一些用户实体属性</p>
 * <p>包括用户名和密码</p>
 * <p>所有用户类都应该继承此类</p>
 */
@Getter
@Setter
@MappedSuperclass
public abstract class EntityBaseUser extends EntityBase {

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;
}
