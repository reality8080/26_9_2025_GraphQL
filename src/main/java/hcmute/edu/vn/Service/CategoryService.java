package hcmute.edu.vn.Service;

import java.util.List;

import hcmute.edu.vn.Entity.Category;

public interface CategoryService {
    Category createCategory(Category category);
    List<Category> getAllCategories();
    Category getCategoryById(Long id);
    List<Category> getCategoriesByUser(Long userId);
    Category updateCategory(Long id, Category updatedCategory);
    void deleteCategory(Long id);
}