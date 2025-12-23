package club.redux.BooklistSystem.entity;

import club.redux.BooklistSystem.entity.base.EntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "booklist_book")
public class EntityBooklistBook extends EntityBase {
    @ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id", referencedColumnName = "id")
    private EntityBook book;

    @ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
    @JoinColumn(name = "booklist_id", referencedColumnName = "id")
    private EntityBooklist booklist;
}
