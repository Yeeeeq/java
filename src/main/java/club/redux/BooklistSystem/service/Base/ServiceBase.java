package club.redux.BooklistSystem.service.Base;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * <p>ServiceBase类是一个抽象类，集成了一些常用的基本方法</p>
 *
 * @param <T> Entity类型
 * @param <R> Repository类型
 */
public abstract class ServiceBase<T, R extends JpaRepository<T, Integer>> {
    protected final R repository;

    protected ServiceBase(R repository) {
        this.repository = repository;
    }

    /**
     * 保存实体对象
     *
     * @param entity 实体对象
     */
    public void save(T entity) {
        repository.save(entity);
    }


    /**
     * 根据指定的ID删除数据
     *
     * @param id 要删除的数据的ID
     */
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }


    /**
     * 根据指定的ID从数据存储中查找并返回对象。
     *
     * @param id 对象的唯一标识符
     * @return 包含对象的Optional对象，如果不存在则为空
     */
    public Optional<T> findById(Integer id) {
        return repository.findById(id);
    }

    /**
     * 查找并返回所有的对象。
     *
     * @return 所有的对象。
     */
    public List<T> findAll() {
        return repository.findAll();
    }
}
