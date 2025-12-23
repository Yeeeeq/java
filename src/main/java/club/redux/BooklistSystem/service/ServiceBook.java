package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryBook;
import club.redux.BooklistSystem.entity.EntityBook;
import club.redux.BooklistSystem.service.Base.ServiceBase;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * <p>ServiceBook是用于处理与书籍相关的业务逻辑的服务类。</p>
 */
@Service
@Transactional
public class ServiceBook extends ServiceBase<EntityBook, RepositoryBook> {

    @Autowired
    public ServiceBook(RepositoryBook repositoryBook) {
        super(repositoryBook);
    }

    public Optional<EntityBook> findByIsbn(String isbn) {
        return this.repository.findByIsbn(isbn);
    }

    public Page<EntityBook> findAllByPage(Pageable pageable) {
        return this.repository.findAll(pageable);
    }

    public Page<EntityBook> findAllByNameContaining(String name, Pageable pageable) {
        return this.repository.findAllByNameContaining(name, pageable);
    }
}
