package club.redux.BooklistSystem.entity;

import club.redux.BooklistSystem.entity.base.EntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "booklist")
public class EntityBooklist extends EntityBase {

    @Column(name = "name")
    private String name;

    @Column(name = "type")
    private String type;

    @Column(name = "introduction")
    private String introduction;

    @Column(name = "cover")
    private String cover;

    @ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private EntityUser user;

    @OneToMany(mappedBy = "booklist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EntityLiked> likes;

    @OneToMany(mappedBy = "booklist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EntityComment> comments;

    @OneToMany(mappedBy = "booklist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EntityBooklistBook> booklistBooks;
}
