package club.redux.BooklistSystem.service;

import club.redux.BooklistSystem.dao.RepositoryLiked;
import club.redux.BooklistSystem.entity.EntityLiked;
import club.redux.BooklistSystem.service.Base.ServiceBase;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@Transactional
public class ServiceLiked extends ServiceBase<EntityLiked, RepositoryLiked> {
    @Autowired
    public ServiceLiked(RepositoryLiked repositoryLikes) {
        super(repositoryLikes);
    }


    public Optional<EntityLiked> findByBooklistIdAndUserId(int userId, int booklistId) {
        return this.repository.findByBooklistIdAndUserId(userId, booklistId);
    }

}
