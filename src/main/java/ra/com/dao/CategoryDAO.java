package ra.com.dao;

import ra.com.entity.Category;

import java.util.List;

public interface CategoryDAO {
    List<Category> findAll();

    boolean save(Category catalog);

    Category findById(int catalogId);

    boolean update(Category catalog);

    boolean delete(int catalogId);
}
