package club.redux.BooklistSystem.entity;

import club.redux.BooklistSystem.entity.base.EntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "book")
public class EntityBook extends EntityBase {

    @Column(name = "name")
    private String name;

    @Column(name = "isbn")
    private String isbn;

    @Column(name = "cover")
    private String cover;

    @Column(name = "likes")
    private int likes;

    @Column(name = "press")
    private String press;

    @Column(name = "introduction")
    private String introduction;

    @Column(name = "author")
    private String author;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EntityComment> comments;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EntityBooklistBook> booklistBooks;
}
