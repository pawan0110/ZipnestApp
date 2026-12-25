package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.CategoryDao;
import com.tcs.zipnest.entity.Category;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "category". Check the data here, then call the DAO. */
public class CategoryBO {
    private final CategoryDao dao;

    public CategoryBO(CategoryDao dao) {
        this.dao = dao;
    }

    public Category add(Category e) {
        validate(e);
        return dao.insert(e);
    }

    public Category getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Category not found: " + id));
    }

    public List<Category> getAll() {
        return dao.findAll();
    }

    public void modify(Category e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Category not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Category not found: " + id);
        }
    }

    private void validate(Category e) {
        if (e == null) {
            throw new BusinessException("Category is missing");
        }
        if (e.getName() == null || e.getName().isBlank()) {
            throw new BusinessException("name is required");
        }
    }
}
