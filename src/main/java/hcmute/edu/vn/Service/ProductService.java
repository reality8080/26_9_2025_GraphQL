package hcmute.edu.vn.Service;

import java.util.List;


import hcmute.edu.vn.Entity.Product;

public interface ProductService {

	public List<Product> getAllProductsSortedByPrice();

	public List<Product> getProductsByCategory(Long categoryId);

	public Product createProduct(Product product);

	public List<Product> getAllProducts();

	public Product getProductById(Long id);

	public Product updateProduct(Long id, Product updatedProduct);

	public void deleteProduct(Long id);
}