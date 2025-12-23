package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryComment;
import club.redux.BooklistSystem.entity.EntityComment;
import club.redux.BooklistSystem.service.Base.ServiceBase;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>ServiceComment是用于处理与评论相关的业务逻辑的服务类。</p>
 */
@Service
@Transactional
public class ServiceComment extends ServiceBase<EntityComment, RepositoryComment> {

    @Autowired
    public ServiceComment(RepositoryComment repositoryComment) {
        super(repositoryComment);
    }

    public List<EntityComment> findCommentsByBooklistId(int id) {
        return this.repository.findAllByBooklistId(id);
    }

    public List<EntityComment> findCommentsByBookId(int id) {
        return this.repository.findAllByBookId(id);
    }

    public void deleteByBooklistId(int booklistId) {
        this.repository.deleteByBooklistId(booklistId);
    }

    public void deleteByBookId(int bookId) {
        this.repository.deleteByBookId(bookId);
    }
}