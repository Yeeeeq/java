package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryBooklistBook;
import club.redux.BooklistSystem.entity.EntityBooklistBook;
import club.redux.BooklistSystem.service.Base.ServiceBase;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServiceBooklistBook extends ServiceBase<EntityBooklistBook, RepositoryBooklistBook> {

    @Autowired
    protected ServiceBooklistBook(RepositoryBooklistBook repository) {
        super(repository);
    }

    public Page<EntityBooklistBook> findAllByBooklistId(int booklistId, Pageable pageable) {
        return this.repository.findAllPageByBooklistId(booklistId, pageable);
    }

    public List<EntityBooklistBook> findAllByBooklistId(int booklistId) {
        return this.repository.findAllByBooklistId(booklistId);
    }

    public Optional<EntityBooklistBook> findByBooklistIdAndBookId(int booklistId, int bookId) {
        return this.repository.findByBooklistIdAndBookId(booklistId, bookId);
    }

    public void deleteByBooklistId(int booklistId) {
        this.repository.deleteByBooklistId(booklistId);
    }

    public void deleteByBookId(int booklistId) {
        this.repository.deleteByBookId(booklistId);
    }
}
