package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryUser;
import club.redux.BooklistSystem.entity.EntityUser;
import club.redux.BooklistSystem.service.Base.ServiceBaseUser;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>ServiceUser是用于处理与用户相关的业务逻辑的服务类。</p>
 */
@Service
@Transactional
public class ServiceUser extends ServiceBaseUser<EntityUser, RepositoryUser> {
    @Autowired
    public ServiceUser(RepositoryUser repositoryUser) {
        super(repositoryUser);
    }

}
