package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryAdministrator;
import club.redux.BooklistSystem.entity.EntityAdministrator;
import club.redux.BooklistSystem.service.Base.ServiceBaseUser;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>ServiceAdministrator是用于处理与管理员相关的业务逻辑的服务类。</p>
 */
@Service
@Transactional
public class ServiceAdministrator extends ServiceBaseUser<EntityAdministrator, RepositoryAdministrator> {

    @Autowired
    public ServiceAdministrator(RepositoryAdministrator repositoryAdministrator) {
        super(repositoryAdministrator);
    }
}
