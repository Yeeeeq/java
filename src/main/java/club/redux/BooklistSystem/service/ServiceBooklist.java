package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryBooklist;
import club.redux.BooklistSystem.entity.EntityBooklist;
import club.redux.BooklistSystem.service.Base.ServiceBase;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * <p>ServiceBooklist是用于处理与书单相关的业务逻辑的服务类。</p>
 */
@Service
@Transactional
public class ServiceBooklist extends ServiceBase<EntityBooklist, RepositoryBooklist> {

    @Autowired
    public ServiceBooklist(RepositoryBooklist repositoryBooklist) {
        super(repositoryBooklist);
    }

    public Page<EntityBooklist> findAll(Pageable pageable) {
        return this.repository.findAll(pageable);
    }

    public Page<EntityBooklist> findAllByLikes(Pageable pageable) {
        return this.repository.findAllByLikes(pageable);
    }

    public Page<EntityBooklist> findAllByUserId(int userId, Pageable pageable) {
        return this.repository.findAllByUserId(userId, pageable);
    }

    public Page<EntityBooklist> findAllByNameContainingAndTypeContaining(String name, String type, Pageable pageable) {
        return this.repository.findAllByNameContainingAndTypeContaining(name, type, pageable);
    }
}