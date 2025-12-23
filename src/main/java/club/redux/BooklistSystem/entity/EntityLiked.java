package club.redux.BooklistSystem.entity;

import club.redux.BooklistSystem.entity.base.EntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "liked")
public class EntityLiked extends EntityBase {
    @ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private EntityUser user;

    @ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
    @JoinColumn(name = "booklist_id", referencedColumnName = "id")
    private EntityBooklist booklist;
}
