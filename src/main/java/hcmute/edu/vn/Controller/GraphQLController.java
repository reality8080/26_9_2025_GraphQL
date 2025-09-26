package hcmute.edu.vn.Controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;

import hcmute.edu.vn.Entity.Category;
import hcmute.edu.vn.Entity.Product;
import hcmute.edu.vn.Entity.User;
import hcmute.edu.vn.Service.CategoryService;
import hcmute.edu.vn.Service.ProductService;
import hcmute.edu.vn.Service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Controller
@RequiredArgsConstructor
@Validated
public class GraphQLController {

    private final UserService userService;
    private final ProductService productService;
    private final CategoryService categoryService;

    // DTOs for input validation
    @Data
    public static class UserInput {
        @NotNull String username;
        @NotNull String email;
        @NotNull String password;
    }

    @Data
    public static class ProductInput {
        @NotNull String name;
        @NotNull Double price;
        String description;
        String images;
        @NotNull Long categoryId;
    }

    @Data
    public static class CategoryInput {
        @NotNull String name;
        String description;
        @NotNull Long userId;
    }

    // Queries
    @QueryMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @QueryMapping
    public User getUserById(@Argument Long id) {
        return userService.getUserById(id);
    }

    @QueryMapping
    public List<Product> getAllProductsSortedByPrice() {
        return productService.getAllProductsSortedByPrice();
    }

    @QueryMapping
    public List<Product> getProductsByCategory(@Argument Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

    @QueryMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @QueryMapping
    public Category getCategoryById(@Argument Long id) {
        return categoryService.getCategoryById(id);
    }

    @QueryMapping
    public List<Category> getCategoriesByUser(@Argument Long userId) {
        return categoryService.getCategoriesByUser(userId);
    }

    // Mutations
    @MutationMapping
    public User createUser(@Argument @Valid UserInput input) {
        User user = new User();
        user.setUsername(input.getUsername());
        user.setEmail(input.getEmail());
        user.setPassword(input.getPassword());
        return userService.createUser(user);
    }

    @MutationMapping
    public User updateUser(@Argument Long id, @Argument @Valid UserInput input) {
        User user = new User();
        user.setUsername(input.getUsername());
        user.setEmail(input.getEmail());
        user.setPassword(input.getPassword());
        return userService.updateUser(id, user);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id) {
        userService.deleteUser(id);
        return true;
    }

    @MutationMapping
    public Product createProduct(@Argument @Valid ProductInput input) {
        Product product = new Product();
        product.setName(input.getName());
        product.setPrice(input.getPrice());
        product.setDescription(input.getDescription());
        product.setImages(input.getImages());
        Category category = categoryService.getCategoryById(input.getCategoryId());
        product.setCategory(category);
        return productService.createProduct(product);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument @Valid ProductInput input) {
        Product product = new Product();
        product.setName(input.getName());
        product.setPrice(input.getPrice());
        product.setDescription(input.getDescription());
        product.setImages(input.getImages());
        Category category = categoryService.getCategoryById(input.getCategoryId());
        product.setCategory(category);
        return productService.updateProduct(id, product);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        productService.deleteProduct(id);
        return true;
    }

    @MutationMapping
    public Category createCategory(@Argument @Valid CategoryInput input) {
        Category category = new Category();
        category.setName(input.getName());
        category.setDescription(input.getDescription());
        User user = userService.getUserById(input.getUserId());
        category.setUser(user);
        return categoryService.createCategory(category);
    }

    @MutationMapping
    public Category updateCategory(@Argument Long id, @Argument @Valid CategoryInput input) {
        Category category = new Category();
        category.setName(input.getName());
        category.setDescription(input.getDescription());
        User user = userService.getUserById(input.getUserId());
        category.setUser(user);
        return categoryService.updateCategory(id, category);
    }

    @MutationMapping
    public Boolean deleteCategory(@Argument Long id) {
        categoryService.deleteCategory(id);
        return true;
    }
}