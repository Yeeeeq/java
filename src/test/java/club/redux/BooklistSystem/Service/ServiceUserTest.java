package club.redux.BooklistSystem.Service;

import club.redux.BooklistSystem.dao.RepositoryUser;
import club.redux.BooklistSystem.entity.EntityUser;
import club.redux.BooklistSystem.service.ServiceUser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@SpringBootTest
public class ServiceUserTest {

    @MockBean
    private RepositoryUser repositoryUser;

    private ServiceUser serviceUser;

    @BeforeEach
    public void setUp() {
        serviceUser = new ServiceUser(repositoryUser);
    }

    @Test
    @Transactional
    public void testFindById() {
        // Create test data
        EntityUser entityUser = new EntityUser();
        entityUser.setId(1);
        entityUser.setUsername("Test User");

        // Mock the behavior of the repository
        Mockito.when(repositoryUser.findById(entityUser.getId())).thenReturn(Optional.of(entityUser));

        if (serviceUser.findById(entityUser.getId()).isPresent()) {
            EntityUser result = serviceUser.findById(entityUser.getId()).get();
            // Verify the result
            Assertions.assertEquals(entityUser, result);
            Assertions.assertEquals(entityUser.getId(), result.getId());
            Assertions.assertEquals(entityUser.getUsername(), result.getUsername());
        } else {
            Assertions.fail("未找到指定的用户");
        }
    }

    @Test
    @Transactional
    public void testFindByUsername() {
        // Create test data
        EntityUser entityUser = new EntityUser();
        entityUser.setId(1);
        entityUser.setUsername("Test User");

        // Mock the behavior of the repository
        Mockito.when(repositoryUser.findByUsername(entityUser.getUsername())).thenReturn(Optional.of(entityUser));

        if (serviceUser.findByUsername(entityUser.getUsername()).isPresent()) {
            // Call the method to be tested
            EntityUser result = serviceUser.findByUsername(entityUser.getUsername()).get();
            // Verify the result
            Assertions.assertEquals(entityUser, result);
            Assertions.assertEquals(entityUser.getId(), result.getId());
            Assertions.assertEquals(entityUser.getUsername(), result.getUsername());
        }
    }

}
