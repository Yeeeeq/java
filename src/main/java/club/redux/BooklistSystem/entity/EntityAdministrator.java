package club.redux.BooklistSystem.entity;

import club.redux.BooklistSystem.entity.base.EntityBaseUser;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "administrator")
public class EntityAdministrator extends EntityBaseUser {
    
}
